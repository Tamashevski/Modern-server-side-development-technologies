package by.khaltura.lab5.command.task;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.service.TaskService;
import by.khaltura.lab5.util.InputValidator;

// Повторная отправка возвращённого модератором черновика
public class ResubmitTaskCommand implements Command {

    private final TaskService taskService = new TaskService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        User customer = SessionHelper.requireCustomer(request);
        try {
            int taskId = InputValidator.id(request.getParameter("id"));
            taskService.resubmit(taskId, customer);
            SessionHelper.flashMessage(request, "Задача повторно отправлена на модерацию");
        } catch (IncorrectDataException e) {
            SessionHelper.flashError(request, e.getMessage());
        }
        return CommandResult.redirectToCommand("my_tasks");
    }
}
