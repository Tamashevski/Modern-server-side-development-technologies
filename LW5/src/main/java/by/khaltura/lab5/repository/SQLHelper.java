package by.khaltura.lab5.repository;

import java.util.Map;
import java.util.StringJoiner;

import by.khaltura.lab5.repository.dbconstants.BidTableConstants;
import by.khaltura.lab5.repository.dbconstants.CategoryTableConstants;
import by.khaltura.lab5.repository.dbconstants.TaskTableConstants;
import by.khaltura.lab5.repository.dbconstants.UserTableConstants;

// Тексты SQL-запросов и построение INSERT по набору полей.
// Значения всегда передаются через «?» (PreparedStatement), а не вставляются в строку
public final class SQLHelper {

    public static final String USER_TABLE = "app_user";
    public static final String CATEGORY_TABLE = "category";
    public static final String TASK_TABLE = "task";
    public static final String BID_TABLE = "bid";

    // ----- пользователи -----
    public static final String SQL_GET_USER_BY_LOGIN = "SELECT "
            + UserTableConstants.ID.getFieldName() + ", " + UserTableConstants.LOGIN.getFieldName() + ", "
            + UserTableConstants.PASSWORD.getFieldName() + ", " + UserTableConstants.FULL_NAME.getFieldName() + ", "
            + UserTableConstants.PHONE.getFieldName() + ", " + UserTableConstants.ROLE.getFieldName()
            + " FROM " + USER_TABLE + " WHERE lower(" + UserTableConstants.LOGIN.getFieldName() + ") = lower(?)";

    // ----- категории -----
    public static final String SQL_GET_CATEGORIES = "SELECT " + CategoryTableConstants.ID.getFieldName() + ", "
            + CategoryTableConstants.NAME.getFieldName() + " FROM " + CATEGORY_TABLE
            + " ORDER BY " + CategoryTableConstants.NAME.getFieldName();

    // ----- задачи: общая часть SELECT с именем заказчика, категорией и числом откликов -----
    private static final String TASK_SELECT = "SELECT t.task_id, t.customer_id, u.full_name AS "
            + TaskTableConstants.CUSTOMER_NAME.getFieldName() + ", t.category_id, c.name AS "
            + TaskTableConstants.CATEGORY_NAME.getFieldName() + ", t.title, t.description, t.budget, t.deadline, "
            + "t.location, t.status, t.moderation_comment, t.created_at, "
            + "(SELECT COUNT(*) FROM bid b WHERE b.task_id = t.task_id AND b.status <> 'CANCELLED') AS "
            + TaskTableConstants.BIDS_COUNT.getFieldName()
            + " FROM task t JOIN app_user u ON u.user_id = t.customer_id"
            + " JOIN category c ON c.category_id = t.category_id ";
    private static final String TASK_ORDER = " ORDER BY t.created_at DESC, t.task_id DESC";

    public static final String SQL_GET_TASKS_BY_STATUS = TASK_SELECT + "WHERE t.status = ?" + TASK_ORDER;
    public static final String SQL_GET_TASKS_BY_STATUS_AND_CATEGORY =
            TASK_SELECT + "WHERE t.status = ? AND t.category_id = ?" + TASK_ORDER;
    public static final String SQL_GET_TASKS_BY_CUSTOMER = TASK_SELECT + "WHERE t.customer_id = ?" + TASK_ORDER;
    public static final String SQL_GET_TASK_BY_ID = TASK_SELECT + "WHERE t.task_id = ?";
    public static final String SQL_GET_ALL_TASKS = TASK_SELECT + TASK_ORDER;

    public static final String SQL_UPDATE_TASK_STATUS = "UPDATE task SET status = ? WHERE task_id = ?";
    public static final String SQL_MODERATE_TASK = "UPDATE task SET status = ?, moderation_comment = ? WHERE task_id = ?";
    public static final String SQL_REJECT_PENDING_BIDS_OF_TASK =
            "UPDATE bid SET status = 'REJECTED' WHERE task_id = ? AND status = 'PENDING'";

    // ----- отклики: общая часть SELECT с заголовком задачи и данными исполнителя -----
    private static final String BID_SELECT = "SELECT b.bid_id, b.task_id, t.title AS "
            + BidTableConstants.TASK_TITLE.getFieldName() + ", b.executor_id, u.full_name AS "
            + BidTableConstants.EXECUTOR_NAME.getFieldName() + ", u.phone AS "
            + BidTableConstants.EXECUTOR_PHONE.getFieldName()
            + ", b.proposed_price, b.deadline, b.proposal_text, b.status"
            + " FROM bid b JOIN task t ON t.task_id = b.task_id JOIN app_user u ON u.user_id = b.executor_id ";

    public static final String SQL_GET_BIDS_BY_TASK = BID_SELECT + "WHERE b.task_id = ? ORDER BY b.proposed_price, b.bid_id";
    public static final String SQL_GET_BIDS_BY_EXECUTOR = BID_SELECT + "WHERE b.executor_id = ? ORDER BY b.created_at DESC, b.bid_id DESC";
    public static final String SQL_GET_BID_BY_ID = BID_SELECT + "WHERE b.bid_id = ?";
    public static final String SQL_GET_BID_BY_TASK_AND_EXECUTOR = BID_SELECT + "WHERE b.task_id = ? AND b.executor_id = ?";
    public static final String SQL_GET_ALL_BIDS = BID_SELECT + "ORDER BY b.bid_id";

    public static final String SQL_UPDATE_BID_STATUS = "UPDATE bid SET status = ? WHERE bid_id = ?";
    public static final String SQL_REACTIVATE_BID =
            "UPDATE bid SET proposed_price = ?, deadline = ?, proposal_text = ?, status = 'PENDING' WHERE bid_id = ?";

    // Выбор исполнителя – три изменения в одной транзакции
    public static final String SQL_ACCEPT_BID = "UPDATE bid SET status = 'ACCEPTED' WHERE bid_id = ? AND status = 'PENDING'";
    public static final String SQL_REJECT_OTHER_BIDS =
            "UPDATE bid SET status = 'REJECTED' WHERE task_id = ? AND bid_id <> ? AND status = 'PENDING'";
    public static final String SQL_START_TASK = "UPDATE task SET status = 'IN_PROGRESS' WHERE task_id = ? AND status = 'PUBLISHED'";

    private SQLHelper() {
    }

    // INSERT INTO table (col1, col2, ...) VALUES (?, ?, ...); порядок столбцов – порядок полей в map
    public static String makeInsertQuery(Map<String, Object> fields, String table) {
        StringJoiner columns = new StringJoiner(", ", "(", ")");
        StringJoiner values = new StringJoiner(", ", "(", ")");
        for (String column : fields.keySet()) {
            columns.add(column);
            values.add("?");
        }
        return "INSERT INTO " + table + " " + columns + " VALUES " + values;
    }
}
