package by.khaltura.lab5.repository.dbconstants;

// Имена столбцов таблицы category
public enum CategoryTableConstants {
    ID("category_id"),
    NAME("name");

    private final String fieldName;

    CategoryTableConstants(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}
