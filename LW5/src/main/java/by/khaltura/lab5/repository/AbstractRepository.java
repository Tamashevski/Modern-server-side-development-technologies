package by.khaltura.lab5.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import by.khaltura.lab5.connection.ConnectionPool;
import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.repository.builder.BuildFactory;
import by.khaltura.lab5.repository.builder.Builder;
import by.khaltura.lab5.repository.specification.NoParameters;
import by.khaltura.lab5.repository.specification.Parameter;

public abstract class AbstractRepository<T> implements Repository<T> {

    protected final ConnectionPool pool = ConnectionPool.getInstance();

    protected abstract String getTableName();

    protected abstract String getIdColumn();

    protected abstract String getBuilderName();

    protected abstract String getSelectAllQuery();

    protected abstract Map<String, Object> getFields(T object);

    @Override
    public List<T> query(String sqlString, Parameter parameter)
            throws RepositoryException {
        Builder<T> builder = BuildFactory.create(getBuilderName());
        Connection connection = pool.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sqlString)) {
            setParameters(statement, parameter.getParameters());
            try (ResultSet resultSet = statement.executeQuery()) {
                List<T> result = new ArrayList<>();
                while (resultSet.next()) {
                    result.add(builder.build(resultSet));
                }
                return result;
            }
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка запроса: " + e.getMessage(), e);
        } finally {
            pool.releaseConnection(connection);
        }
    }

    @Override
    public Optional<T> queryForSingleResult(String sqlString, Parameter parameter)
            throws RepositoryException {
        List<T> result = query(sqlString, parameter);
        return result.isEmpty() ? Optional.empty() : Optional.of(result.get(0));
    }

    @Override
    public List<T> findAll() throws RepositoryException {
        return query(getSelectAllQuery(), new NoParameters());
    }

    @Override
    public Integer save(T object) throws RepositoryException {
        Map<String, Object> fields = getFields(object);
        String sql = SQLHelper.makeInsertQuery(fields, getTableName());
        Connection connection = pool.getConnection();
        String[] keyColumns = {getIdColumn()};
        try (PreparedStatement statement = connection.prepareStatement(sql, keyColumns)) {
            setParameters(statement, new ArrayList<>(fields.values()));
            statement.executeUpdate();
            try (ResultSet keys = statement.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : null;
            }
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка сохранения: " + e.getMessage(), e);
        } finally {
            pool.releaseConnection(connection);
        }
    }

    @Override
    public int update(String sqlString, Parameter parameter)
            throws RepositoryException {
        Connection connection = pool.getConnection();
        try (PreparedStatement statement = connection.prepareStatement(sqlString)) {
            setParameters(statement, parameter.getParameters());
            return statement.executeUpdate();
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка изменения: " + e.getMessage(), e);
        } finally {
            pool.releaseConnection(connection);
        }
    }

    protected static void setParameters(PreparedStatement statement, List<Object> values)
            throws SQLException {
        for (int i = 0; i < values.size(); i++) {
            statement.setObject(i + 1, values.get(i));
        }
    }

    protected static int executeUpdate(Connection connection, String sql, Object... values)
            throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            setParameters(statement, Arrays.asList(values));
            return statement.executeUpdate();
        }
    }
}
