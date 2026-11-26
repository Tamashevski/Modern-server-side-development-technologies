package by.khaltura.lab5.exception;

// Пользователь не вошёл в систему или у его роли нет доступа к команде.
// Контроллер перенаправляет на страницу входа
public class AccessDeniedException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public AccessDeniedException(String message) {
        super(message);
    }
}
