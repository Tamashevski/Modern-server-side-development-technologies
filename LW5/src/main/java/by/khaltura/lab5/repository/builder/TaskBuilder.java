package by.khaltura.lab5.repository.builder;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.model.Task;
import by.khaltura.lab5.model.TaskStatus;
import by.khaltura.lab5.repository.dbconstants.TaskTableConstants;

public class TaskBuilder implements Builder<Task> {

    @Override
    public Task build(ResultSet resultSet) throws RepositoryException {
        try {
            Task task = new Task();
            task.setId(resultSet.getInt(TaskTableConstants.ID.getFieldName()));
            task.setCustomerId(resultSet.getInt(TaskTableConstants.CUSTOMER_ID.getFieldName()));
            task.setCustomerName(resultSet.getString(TaskTableConstants.CUSTOMER_NAME.getFieldName()));
            task.setCategoryId(resultSet.getInt(TaskTableConstants.CATEGORY_ID.getFieldName()));
            task.setCategoryName(resultSet.getString(TaskTableConstants.CATEGORY_NAME.getFieldName()));
            task.setTitle(resultSet.getString(TaskTableConstants.TITLE.getFieldName()));
            task.setDescription(resultSet.getString(TaskTableConstants.DESCRIPTION.getFieldName()));
            task.setBudget(resultSet.getBigDecimal(TaskTableConstants.BUDGET.getFieldName()));
            Date deadline = resultSet.getDate(TaskTableConstants.DEADLINE.getFieldName());
            task.setDeadline(deadline == null ? null : deadline.toLocalDate());
            task.setLocation(resultSet.getString(TaskTableConstants.LOCATION.getFieldName()));
            task.setStatus(TaskStatus.valueOf(resultSet.getString(TaskTableConstants.STATUS.getFieldName())));
            task.setModerationComment(resultSet.getString(TaskTableConstants.MODERATION_COMMENT.getFieldName()));
            Timestamp created = resultSet.getTimestamp(TaskTableConstants.CREATED_AT.getFieldName());
            task.setCreatedAt(created == null ? null : created.toLocalDateTime());
            task.setBidsCount(resultSet.getInt(TaskTableConstants.BIDS_COUNT.getFieldName()));
            return task;
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка чтения задачи", e);
        }
    }
}
