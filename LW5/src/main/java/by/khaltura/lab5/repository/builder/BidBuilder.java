package by.khaltura.lab5.repository.builder;

import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.model.Bid;
import by.khaltura.lab5.model.BidStatus;
import by.khaltura.lab5.repository.dbconstants.BidTableConstants;

public class BidBuilder implements Builder<Bid> {

    @Override
    public Bid build(ResultSet resultSet) throws RepositoryException {
        try {
            Bid bid = new Bid();
            bid.setId(resultSet.getInt(BidTableConstants.ID.getFieldName()));
            bid.setTaskId(resultSet.getInt(BidTableConstants.TASK_ID.getFieldName()));
            bid.setTaskTitle(resultSet.getString(BidTableConstants.TASK_TITLE.getFieldName()));
            bid.setExecutorId(resultSet.getInt(BidTableConstants.EXECUTOR_ID.getFieldName()));
            bid.setExecutorName(resultSet.getString(BidTableConstants.EXECUTOR_NAME.getFieldName()));
            bid.setExecutorPhone(resultSet.getString(BidTableConstants.EXECUTOR_PHONE.getFieldName()));
            bid.setPrice(resultSet.getBigDecimal(BidTableConstants.PRICE.getFieldName()));
            Date deadline = resultSet.getDate(BidTableConstants.DEADLINE.getFieldName());
            bid.setDeadline(deadline == null ? null : deadline.toLocalDate());
            bid.setText(resultSet.getString(BidTableConstants.TEXT.getFieldName()));
            bid.setStatus(BidStatus.valueOf(resultSet.getString(BidTableConstants.STATUS.getFieldName())));
            return bid;
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка чтения отклика", e);
        }
    }
}
