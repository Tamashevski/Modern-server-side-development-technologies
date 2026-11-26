package by.khaltura.lab5.repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.model.Bid;
import by.khaltura.lab5.repository.builder.BuildFactory;
import by.khaltura.lab5.repository.dbconstants.BidTableConstants;

public class BidRepository extends AbstractRepository<Bid> {

    @Override
    protected String getTableName() {
        return SQLHelper.BID_TABLE;
    }

    @Override
    protected String getIdColumn() {
        return BidTableConstants.ID.getFieldName();
    }

    @Override
    protected String getBuilderName() {
        return BuildFactory.BID;
    }

    @Override
    protected String getSelectAllQuery() {
        return SQLHelper.SQL_GET_ALL_BIDS;
    }

    @Override
    protected Map<String, Object> getFields(Bid bid) {
        Map<String, Object> fields = new LinkedHashMap<>();
        fields.put(BidTableConstants.TASK_ID.getFieldName(), bid.getTaskId());
        fields.put(BidTableConstants.EXECUTOR_ID.getFieldName(), bid.getExecutorId());
        fields.put(BidTableConstants.PRICE.getFieldName(), bid.getPrice());
        fields.put(BidTableConstants.DEADLINE.getFieldName(), bid.getDeadline());
        fields.put(BidTableConstants.TEXT.getFieldName(), bid.getText());
        fields.put(BidTableConstants.STATUS.getFieldName(), bid.getStatus().name());
        return fields;
    }

    // Выбор исполнителя одной транзакцией: отклик принимается, остальные ожидающие
    // отклоняются, задача переходит «в работу». Условия WHERE ... status = 'PENDING' / 'PUBLISHED'
    // защищают от двойного выбора: если кто-то успел раньше, изменится 0 строк и транзакция откатится
    public boolean acceptBid(int bidId, int taskId) throws RepositoryException {
        Connection connection = pool.getConnection();
        try {
            connection.setAutoCommit(false);
            int accepted = executeUpdate(connection, SQLHelper.SQL_ACCEPT_BID, bidId);
            int started = executeUpdate(connection, SQLHelper.SQL_START_TASK, taskId);
            if (accepted != 1 || started != 1) {
                connection.rollback();
                return false;
            }
            executeUpdate(connection, SQLHelper.SQL_REJECT_OTHER_BIDS, taskId, bidId);
            connection.commit();
            return true;
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка выбора исполнителя: " + e.getMessage(), e);
        } finally {
            pool.releaseConnection(connection);
        }
    }
}
