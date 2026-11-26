package by.khaltura.lab5.exception;

// Некорректные данные от пользователя или нарушение правил предметной области.
// Сообщение показывается пользователю на странице
public class IncorrectDataException extends Exception {

    private static final long serialVersionUID = 1L;

    public IncorrectDataException(String message) {
        super(message);
    }

    public IncorrectDataException(String message, Throwable cause) {
        super(message, cause);
    }

    public IncorrectDataException(Throwable cause) {
        super(cause);
    }
}
