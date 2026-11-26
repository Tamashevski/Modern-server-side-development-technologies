package by.khaltura.lab5.command.authorization;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;

public class LogoutCommand implements Command {

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return CommandResult.redirectToCommand("login_page");
    }
}
