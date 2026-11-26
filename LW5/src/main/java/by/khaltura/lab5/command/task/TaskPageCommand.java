package by.khaltura.lab5.command.task;

import java.time.LocalDate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.Task;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.service.BidService;
import by.khaltura.lab5.service.TaskService;
import by.khaltura.lab5.util.InputValidator;
import by.khaltura.lab5.util.pages.Page;

public class TaskPageCommand implements Command {

    private final TaskService taskService = new TaskService();
    private final BidService bidService = new BidService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response)
            throws ServiceException, IncorrectDataException {
        int taskId = InputValidator.id(request.getParameter("id"));
        User user = SessionHelper.currentUser(request);
        Task task = taskService.findVisible(taskId, user);
        request.setAttribute(RequestAttribute.TASK, task);
        if (user != null && (user.isAdmin() || user.getId() == task.getCustomerId())) {
            request.setAttribute(RequestAttribute.BIDS, bidService.byTask(taskId));
        } else if (user != null && user.isExecutor()) {
            request.setAttribute(RequestAttribute.OWN_BID, bidService.own(taskId, user).orElse(null));
        }
        request.setAttribute(RequestAttribute.MIN_DATE, LocalDate.now().toString());
        return CommandResult.forward(Page.TASK_PAGE);
    }
}
