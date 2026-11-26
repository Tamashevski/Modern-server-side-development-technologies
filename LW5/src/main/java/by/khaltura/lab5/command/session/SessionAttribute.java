package by.khaltura.lab5.command.session;

// Имена атрибутов HTTP-сессии
public final class SessionAttribute {

    public static final String USER = "user";
    public static final String CSRF_TOKEN = "csrfToken";
    public static final String FLASH_MESSAGE = "flashMessage";
    public static final String FLASH_ERROR = "flashError";

    private SessionAttribute() {
    }
}
