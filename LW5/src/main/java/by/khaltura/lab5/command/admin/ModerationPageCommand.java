package by.khaltura.lab5.command.admin;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.service.TaskService;
import by.khaltura.lab5.util.pages.Page;

public class ModerationPageCommand implements Command {

    private final TaskService taskService = new TaskService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        SessionHelper.requireAdmin(request);
        request.setAttribute(RequestAttribute.TASKS, taskService.moderationQueue());
        return CommandResult.forward(Page.MODERATION_PAGE);
    }
}
