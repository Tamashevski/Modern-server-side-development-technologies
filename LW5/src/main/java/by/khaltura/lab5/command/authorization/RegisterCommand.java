package by.khaltura.lab5.command.authorization;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.Role;
import by.khaltura.lab5.service.UserService;
import by.khaltura.lab5.util.InputValidator;
import by.khaltura.lab5.util.pages.Page;

public class RegisterCommand implements Command {

    private final UserService userService = new UserService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        try {
            String login = InputValidator.login(request.getParameter("login"));
            String password = InputValidator.password(request.getParameter("password"));
            if (!password.equals(request.getParameter("passwordRepeat"))) {
                throw new IncorrectDataException("Пароли не совпадают");
            }
            String fullName = InputValidator.required(request.getParameter("fullName"), "ФИО", 3, 100);
            String phone = InputValidator.phone(request.getParameter("phone"));
            Role role;
            try {
                role = Role.valueOf(request.getParameter("role"));
            } catch (IllegalArgumentException | NullPointerException e) {
                throw new IncorrectDataException("Выберите роль");
            }
            userService.register(login, password, fullName, phone, role);
            SessionHelper.flashMessage(request, "Регистрация прошла успешно. Войдите с новым логином");
            return CommandResult.redirectToCommand("login_page");
        } catch (IncorrectDataException e) {
            // Возврат на форму: введённые значения доступны на странице через ${param...}
            request.setAttribute(RequestAttribute.ERROR_MESSAGE, e.getMessage());
            request.setAttribute(RequestAttribute.ROLES, ShowRegisterPageCommand.REGISTRATION_ROLES);
            return CommandResult.forward(Page.REGISTER_PAGE);
        }
    }
}
