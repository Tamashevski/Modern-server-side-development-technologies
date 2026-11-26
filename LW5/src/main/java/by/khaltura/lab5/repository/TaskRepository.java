package by.khaltura.lab5.repository;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.model.Task;
import by.khaltura.lab5.model.TaskStatus;
import by.khaltura.lab5.repository.builder.BuildFactory;
import by.khaltura.lab5.repository.dbconstants.TaskTableConstants;

public class TaskRepository extends AbstractRepository<Task> {

    @Override
    protected String getTableName() {
        return SQLHelper.TASK_TABLE;
    }

    @Override
    protected String getIdColumn() {
        return TaskTableConstants.ID.getFieldName();
    }

    @Override
    protected String getBuilderName() {
        return BuildFactory.TASK;
    }

    @Override
    protected String getSelectAllQuery() {
        return SQLHelper.SQL_GET_ALL_TASKS;
    }

    @Override
    protected Map<String, Object> getFields(Task task) {
        Map<String, Object> fields = new LinkedHashMap<>();
        fields.put(TaskTableConstants.CUSTOMER_ID.getFieldName(), task.getCustomerId());
        fields.put(TaskTableConstants.CATEGORY_ID.getFieldName(), task.getCategoryId());
        fields.put(TaskTableConstants.TITLE.getFieldName(), task.getTitle());
        fields.put(TaskTableConstants.DESCRIPTION.getFieldName(), task.getDescription());
        fields.put(TaskTableConstants.BUDGET.getFieldName(), task.getBudget());
        fields.put(TaskTableConstants.DEADLINE.getFieldName(), task.getDeadline());
        fields.put(TaskTableConstants.LOCATION.getFieldName(), task.getLocation());
        fields.put(TaskTableConstants.STATUS.getFieldName(), task.getStatus().name());
        return fields;
    }

    // Отмена задачи: задача и её ожидающие отклики меняются в одной транзакции
    public void cancelTask(int taskId) throws RepositoryException {
        Connection connection = pool.getConnection();
        try {
            connection.setAutoCommit(false);
            executeUpdate(connection, SQLHelper.SQL_UPDATE_TASK_STATUS, TaskStatus.CANCELLED.name(), taskId);
            executeUpdate(connection, SQLHelper.SQL_REJECT_PENDING_BIDS_OF_TASK, taskId);
            connection.commit();
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка отмены задачи: " + e.getMessage(), e);
        } finally {
            // releaseConnection откатит незафиксированную транзакцию и вернёт автофиксацию
            pool.releaseConnection(connection);
        }
    }
}
