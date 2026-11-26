package by.khaltura.lab5.util.pages;

// Все страницы приложения. JSP лежат в WEB-INF и недоступны напрямую из браузера –
// только через контроллер
public enum Page {
    LOGIN_PAGE("/WEB-INF/views/login.jsp"),
    REGISTER_PAGE("/WEB-INF/views/register.jsp"),
    WELCOME_PAGE("/WEB-INF/views/welcome.jsp"),
    TASK_PAGE("/WEB-INF/views/task.jsp"),
    TASK_FORM_PAGE("/WEB-INF/views/task-form.jsp"),
    MY_TASKS_PAGE("/WEB-INF/views/my-tasks.jsp"),
    MY_BIDS_PAGE("/WEB-INF/views/my-bids.jsp"),
    MODERATION_PAGE("/WEB-INF/views/moderation.jsp"),
    ERROR_PAGE("/WEB-INF/views/errorpage.jsp");

    private final String value;

    Page(String value) {
        this.value = value;
    }

    public String getPage() {
        return value;
    }
}
