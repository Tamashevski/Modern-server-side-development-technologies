package by.khaltura.lab5.repository.dbconstants;

// Имена столбцов таблицы bid и вычисляемых столбцов запросов (TASK_TITLE, EXECUTOR_NAME, EXECUTOR_PHONE)
public enum BidTableConstants {
    ID("bid_id"),
    TASK_ID("task_id"),
    EXECUTOR_ID("executor_id"),
    PRICE("proposed_price"),
    DEADLINE("deadline"),
    TEXT("proposal_text"),
    STATUS("status"),
    TASK_TITLE("task_title"),
    EXECUTOR_NAME("executor_name"),
    EXECUTOR_PHONE("executor_phone");

    private final String fieldName;

    BidTableConstants(String fieldName) {
        this.fieldName = fieldName;
    }

    public String getFieldName() {
        return fieldName;
    }
}
