package by.khaltura.lab5.command.task;

import java.math.BigDecimal;
import java.time.LocalDate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.service.CategoryService;
import by.khaltura.lab5.service.TaskService;
import by.khaltura.lab5.util.InputValidator;
import by.khaltura.lab5.util.pages.Page;

public class CreateTaskCommand implements Command {

    private final TaskService taskService = new TaskService();
    private final CategoryService categoryService = new CategoryService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        User customer = SessionHelper.requireCustomer(request);
        try {
            int categoryId = InputValidator.id(request.getParameter("categoryId"));
            String title = InputValidator.required(request.getParameter("title"), "Заголовок", 5, 255);
            String description = InputValidator.required(request.getParameter("description"), "Описание", 10, 5000);
            BigDecimal budget = InputValidator.money(request.getParameter("budget"), "Бюджет");
            LocalDate deadline = InputValidator.futureDate(request.getParameter("deadline"), "Срок");
            String location = InputValidator.optional(request.getParameter("location"), 255);
            int id = taskService.create(customer, categoryId, title, description, budget, deadline, location);
            SessionHelper.flashMessage(request, "Задача создана и отправлена на модерацию");
            return CommandResult.redirect("/controller?command=task&id=" + id);
        } catch (IncorrectDataException e) {
            request.setAttribute(RequestAttribute.ERROR_MESSAGE, e.getMessage());
            request.setAttribute(RequestAttribute.CATEGORIES, categoryService.findAll());
            request.setAttribute(RequestAttribute.MIN_DATE, LocalDate.now().toString());
            return CommandResult.forward(Page.TASK_FORM_PAGE);
        }
    }
}
