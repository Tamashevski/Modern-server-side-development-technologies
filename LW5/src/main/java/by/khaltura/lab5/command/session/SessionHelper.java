package by.khaltura.lab5.command.session;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import by.khaltura.lab5.exception.AccessDeniedException;
import by.khaltura.lab5.model.User;

// Работа с сессией: текущий пользователь, проверка прав и «одноразовые» сообщения.
// Одноразовое (flash) сообщение кладётся в сессию перед redirect и удаляется
// после показа на следующей странице
public final class SessionHelper {

    private SessionHelper() {
    }

    public static User currentUser(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        return session == null ? null : (User) session.getAttribute(SessionAttribute.USER);
    }

    public static User requireUser(HttpServletRequest request) {
        User user = currentUser(request);
        if (user == null) {
            throw new AccessDeniedException("Войдите в систему");
        }
        return user;
    }

    public static User requireCustomer(HttpServletRequest request) {
        User user = requireUser(request);
        if (!user.isCustomer()) {
            throw new AccessDeniedException("Действие доступно только заказчикам");
        }
        return user;
    }

    public static User requireExecutor(HttpServletRequest request) {
        User user = requireUser(request);
        if (!user.isExecutor()) {
            throw new AccessDeniedException("Действие доступно только исполнителям");
        }
        return user;
    }

    public static User requireAdmin(HttpServletRequest request) {
        User user = requireUser(request);
        if (!user.isAdmin()) {
            throw new AccessDeniedException("Действие доступно только администратору");
        }
        return user;
    }

    public static void flashMessage(HttpServletRequest request, String message) {
        request.getSession().setAttribute(SessionAttribute.FLASH_MESSAGE, message);
    }

    public static void flashError(HttpServletRequest request, String message) {
        request.getSession().setAttribute(SessionAttribute.FLASH_ERROR, message);
    }
}
