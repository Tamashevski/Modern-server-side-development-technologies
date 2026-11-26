package by.khaltura.lab5.repository.dbconstants;

// Имена столбцов таблицы task и вычисляемых столбцов запросов (CUSTOMER_NAME, CATEGORY_NAME, BIDS_COUNT)
public enum TaskTableConstants {
    ID("task_id"),
    CUSTOMER_ID("customer_id"),
    CATEGORY_ID("category_id"),
    TITLE("title"),
    DESCRIPTION("description"),
    BUDGET("budget"),
    DEADLINE("deadline"),
    LOCATION("location"),
    STATUS("status"),
    MODERATION_COMMENT("moderation_comment"),
    CREATED_AT("created_at"),
    CUSTOMER_NAME("customer_name"),
    CATEGORY_NAME("category_name"),
    BIDS_COUNT("bids_count");

    private final String fieldName;

    TaskTableConstants(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}
