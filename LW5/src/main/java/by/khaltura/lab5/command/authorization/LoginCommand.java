package by.khaltura.lab5.command.authorization;

import java.util.Optional;
import java.util.logging.Logger;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionAttribute;
import by.khaltura.lab5.controller.CsrfProtection;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.service.UserService;
import by.khaltura.lab5.util.pages.Page;

public class LoginCommand implements Command {

    private static final Logger logger = Logger.getLogger(LoginCommand.class.getName());

    private final UserService userService = new UserService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        String login = request.getParameter("login");
        String password = request.getParameter("password");
        if (login == null || login.isBlank() || password == null || password.isEmpty()) {
            request.setAttribute(RequestAttribute.ERROR_MESSAGE, "Введите логин и пароль");
            return CommandResult.forward(Page.LOGIN_PAGE);
        }
        Optional<User> user = userService.login(login.trim(), password);
        if (user.isEmpty()) {
            logger.info("Неудачная попытка входа: " + login);
            // Одинаковое сообщение для неверного логина и пароля – не раскрываем, какие логины существуют
            request.setAttribute(RequestAttribute.ERROR_MESSAGE, "Неверный логин или пароль");
            return CommandResult.forward(Page.LOGIN_PAGE);
        }
        // Новая сессия после входа защищает от фиксации сессии (session fixation)
        HttpSession old = request.getSession(false);
        if (old != null) {
            old.invalidate();
        }
        HttpSession session = request.getSession(true);
        session.setAttribute(SessionAttribute.USER, user.get());
        CsrfProtection.newToken(session);
        logger.info("Пользователь вошёл: " + user.get().getLogin());
        return CommandResult.redirectToCommand("welcome");
    }
}
