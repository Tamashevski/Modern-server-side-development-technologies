package by.khaltura.lab5.command.admin;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.service.TaskService;
import by.khaltura.lab5.util.InputValidator;

// Решение модератора: decision=approve – опубликовать, decision=reject – вернуть с комментарием
public class ModerateCommand implements Command {

    private final TaskService taskService = new TaskService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        SessionHelper.requireAdmin(request);
        try {
            int taskId = InputValidator.id(request.getParameter("id"));
            boolean approve = "approve".equals(request.getParameter("decision"));
            String comment = InputValidator.optional(request.getParameter("comment"), 1000);
            taskService.moderate(taskId, approve, comment);
            SessionHelper.flashMessage(request, approve ? "Задача опубликована" : "Задача возвращена заказчику");
        } catch (IncorrectDataException e) {
            SessionHelper.flashError(request, e.getMessage());
        }
        return CommandResult.redirectToCommand("moderation");
    }
}
