package by.khaltura.lab5.connection;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;
import java.util.ResourceBundle;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

import by.khaltura.lab5.exception.RepositoryException;

public final class ConnectionPool {

    private static final Logger logger = Logger.getLogger(ConnectionPool.class.getName());
    private static final String PROPERTY_PATH = "db";
    private static final int WAIT_SECONDS = 10;

    private static volatile ConnectionPool instance;
    private static final ReentrantLock lock = new ReentrantLock();

    private final BlockingQueue<Connection> freeConnections;
    private final BlockingQueue<Connection> usedConnections;

    private ConnectionPool() {
        ResourceBundle resource = ResourceBundle.getBundle(PROPERTY_PATH);
        String driver = resource.getString("db.driver");
        String url = resource.getString("db.url");
        String user = resource.getString("db.user");
        String pass = resource.getString("db.password");
        int size = Integer.parseInt(resource.getString("db.poolsize").trim());
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("JDBC-драйвер не найден: " + driver, e);
        }
        freeConnections = new ArrayBlockingQueue<>(size);
        usedConnections = new ArrayBlockingQueue<>(size);
        for (int i = 0; i < size; i++) {
            try {
                freeConnections.add(DriverManager.getConnection(url, user, pass));
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Не удалось открыть соединение с БД", e);
            }
        }
        if (freeConnections.isEmpty()) {
            throw new IllegalStateException("Не удалось открыть ни одного соединения с БД: проверьте db.properties");
        }
        logger.info("Пул соединений создан, соединений: " + freeConnections.size());
    }

    public static ConnectionPool getInstance() {
        if (instance == null) {
            lock.lock();
            try {
                if (instance == null) {
                    instance = new ConnectionPool();
                }
            } finally {
                lock.unlock();
            }
        }
        return instance;
    }

    public Connection getConnection() throws RepositoryException {
        try {
            Connection connection = freeConnections.poll(WAIT_SECONDS, TimeUnit.SECONDS);
            if (connection == null) {
                throw new RepositoryException("Нет свободных соединений с БД");
            }
            usedConnections.offer(connection);
            logger.fine("Соединение выдано, свободных: " + freeConnections.size());
            return connection;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RepositoryException("Ожидание соединения прервано", e);
        }
    }


    public void releaseConnection(Connection connection) {
        if (connection == null) {
            return;
        }
        try {
            if (!connection.getAutoCommit()) {
                connection.rollback();
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            logger.log(Level.WARNING, "Не удалось восстановить состояние соединения", e);
        }
        if (usedConnections.remove(connection)) {
            freeConnections.offer(connection);
            logger.fine("Соединение возвращено, свободных: " + freeConnections.size());
        }
    }

    public static void shutdown() {
        if (instance != null) {
            instance.destroyPool();
        }
    }

    public void destroyPool() {
        for (Connection c : freeConnections) {
            closeQuietly(c);
        }
        for (Connection c : usedConnections) {
            closeQuietly(c);
        }
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            try {
                DriverManager.deregisterDriver(drivers.nextElement());
            } catch (SQLException e) {
                logger.log(Level.WARNING, "Не удалось отменить регистрацию драйвера", e);
            }
        }
        logger.info("Пул соединений закрыт");
    }

    private static void closeQuietly(Connection c) {
        try {
            c.close();
        } catch (SQLException e) {
            logger.log(Level.WARNING, "Ошибка закрытия соединения", e);
        }
    }
}
