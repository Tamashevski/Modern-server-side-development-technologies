package by.khaltura.lab5.repository.builder;

import java.sql.ResultSet;
import java.sql.SQLException;

import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.model.Category;
import by.khaltura.lab5.repository.dbconstants.CategoryTableConstants;

public class CategoryBuilder implements Builder<Category> {

    @Override
    public Category build(ResultSet resultSet) throws RepositoryException {
        try {
            return new Category(resultSet.getInt(CategoryTableConstants.ID.getFieldName()),
                    resultSet.getString(CategoryTableConstants.NAME.getFieldName()));
        } catch (SQLException e) {
            throw new RepositoryException("Ошибка чтения категории", e);
        }
    }
}
