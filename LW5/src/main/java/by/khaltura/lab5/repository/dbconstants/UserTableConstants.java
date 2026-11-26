package by.khaltura.lab5.repository.dbconstants;

// Имена столбцов таблицы app_user. При переименовании столбца меняется только это перечисление
public enum UserTableConstants {
    ID("user_id"),
    LOGIN("login"),
    PASSWORD("password"),
    FULL_NAME("full_name"),
    PHONE("phone"),
    ROLE("role");

    private final String fieldName;

    UserTableConstants(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}
