package by.khaltura.lab5.command.authorization;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.model.Role;
import by.khaltura.lab5.util.pages.Page;

public class ShowRegisterPageCommand implements Command {

    static final Role[] REGISTRATION_ROLES = {Role.CUSTOMER, Role.EXECUTOR, Role.CUSTOMER_EXECUTOR};

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) {
        request.setAttribute(RequestAttribute.ROLES, REGISTRATION_ROLES);
        return CommandResult.forward(Page.REGISTER_PAGE);
    }
}
