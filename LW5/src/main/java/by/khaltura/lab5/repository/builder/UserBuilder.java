package by.khaltura.lab5.repository.builder;

import java.sql.ResultSet;
import java.sql.SQLException;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.model.Role;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.repository.dbconstants.UserTableConstants;

public class UserBuilder implements Builder<User> {

    @Override
    public User build(ResultSet resultSet) throws RepositoryException {
        try {
            User user = new User();
            user.setId(resultSet.getInt(UserTableConstants.ID.getFieldName()));
            user.setLogin(resultSet.getString(UserTableConstants.LOGIN.getFieldName()));
            user.setPassword(resultSet.getBytes(UserTableConstants.PASSWORD.getFieldName()));
            user.setFullName(resultSet.getString(UserTableConstants.FULL_NAME.getFieldName()));
            user.setPhone(resultSet.getString(UserTableConstants.PHONE.getFieldName()));
            user.setRole(Role.valueOf(resultSet.getString(UserTableConstants.ROLE.getFieldName())));
            return user;
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка чтения пользователя", e);
        }
    }
}
