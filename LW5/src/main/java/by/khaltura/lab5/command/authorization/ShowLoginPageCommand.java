package by.khaltura.lab5.command.authorization;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.util.pages.Page;

public class ShowLoginPageCommand implements Command {

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) {
        return CommandResult.forward(Page.LOGIN_PAGE);
    }
}
