package by.khaltura.lab5.command.task;

import java.time.LocalDate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.service.CategoryService;
import by.khaltura.lab5.util.pages.Page;

public class NewTaskPageCommand implements Command {

    private final CategoryService categoryService = new CategoryService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        SessionHelper.requireCustomer(request);
        request.setAttribute(RequestAttribute.CATEGORIES, categoryService.findAll());
        request.setAttribute(RequestAttribute.MIN_DATE, LocalDate.now().toString());
        return CommandResult.forward(Page.TASK_FORM_PAGE);
    }
}
