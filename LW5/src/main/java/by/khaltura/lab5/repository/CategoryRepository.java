package by.khaltura.lab5.repository;

import java.util.LinkedHashMap;
import java.util.Map;

import by.khaltura.lab5.model.Category;
import by.khaltura.lab5.repository.builder.BuildFactory;
import by.khaltura.lab5.repository.dbconstants.CategoryTableConstants;

public class CategoryRepository extends AbstractRepository<Category> {

    @Override
    protected String getTableName() {
        return SQLHelper.CATEGORY_TABLE;
    }

    @Override
    protected String getIdColumn() {
        return CategoryTableConstants.ID.getFieldName();
    }

    @Override
    protected String getBuilderName() {
        return BuildFactory.CATEGORY;
    }

    @Override
    protected String getSelectAllQuery() {
        return SQLHelper.SQL_GET_CATEGORIES;
    }

    @Override
    protected Map<String, Object> getFields(Category category) {
        Map<String, Object> fields = new LinkedHashMap<>();
        fields.put(CategoryTableConstants.NAME.getFieldName(), category.getName());
        return fields;
    }
}
