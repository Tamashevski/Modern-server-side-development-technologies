package by.khaltura.lab5.repository;

import java.util.LinkedHashMap;
import java.util.Map;

import by.khaltura.lab5.model.User;
import by.khaltura.lab5.repository.builder.BuildFactory;
import by.khaltura.lab5.repository.dbconstants.UserTableConstants;

public class UserRepository extends AbstractRepository<User> {

    @Override
    protected String getTableName() {
        return SQLHelper.USER_TABLE;
    }

    @Override
    protected String getIdColumn() {
        return UserTableConstants.ID.getFieldName();
    }

    @Override
    protected String getBuilderName() {
        return BuildFactory.USER;
    }

    @Override
    protected String getSelectAllQuery() {
        return "SELECT * FROM " + SQLHelper.USER_TABLE + " ORDER BY " + UserTableConstants.ID.getFieldName();
    }

    @Override
    protected Map<String, Object> getFields(User user) {
        Map<String, Object> fields = new LinkedHashMap<>();
        fields.put(UserTableConstants.LOGIN.getFieldName(), user.getLogin());
        fields.put(UserTableConstants.PASSWORD.getFieldName(), user.getPassword());
        fields.put(UserTableConstants.FULL_NAME.getFieldName(), user.getFullName());
        fields.put(UserTableConstants.PHONE.getFieldName(), user.getPhone());
        fields.put(UserTableConstants.ROLE.getFieldName(), user.getRole().name());
        return fields;
    }
}
