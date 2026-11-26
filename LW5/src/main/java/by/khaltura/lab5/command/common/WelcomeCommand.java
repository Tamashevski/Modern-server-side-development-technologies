package by.khaltura.lab5.command.common;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.service.CategoryService;
import by.khaltura.lab5.service.TaskService;
import by.khaltura.lab5.util.InputValidator;
import by.khaltura.lab5.util.pages.Page;

public class WelcomeCommand implements Command {

    private final TaskService taskService = new TaskService();
    private final CategoryService categoryService = new CategoryService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response)
            throws ServiceException, IncorrectDataException {
        String categoryParam = request.getParameter("category");
        Integer categoryId = categoryParam == null || categoryParam.isBlank() ? null : InputValidator.id(categoryParam);
        request.setAttribute(RequestAttribute.CATEGORIES, categoryService.findAll());
        request.setAttribute(RequestAttribute.SELECTED_CATEGORY, categoryId);
        request.setAttribute(RequestAttribute.TASKS, taskService.feed(categoryId));
        return CommandResult.forward(Page.WELCOME_PAGE);
    }
}
