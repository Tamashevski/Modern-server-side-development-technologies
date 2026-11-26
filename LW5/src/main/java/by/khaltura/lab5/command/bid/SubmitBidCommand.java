package by.khaltura.lab5.command.bid;

import java.math.BigDecimal;
import java.time.LocalDate;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.service.BidService;
import by.khaltura.lab5.util.InputValidator;

public class SubmitBidCommand implements Command {

    private final BidService bidService = new BidService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response)
            throws ServiceException, IncorrectDataException {
        User executor = SessionHelper.requireExecutor(request);
        int taskId = InputValidator.id(request.getParameter("taskId"));
        try {
            BigDecimal price = InputValidator.money(request.getParameter("price"), "Цена");
            LocalDate deadline = InputValidator.futureDate(request.getParameter("deadline"), "Срок выполнения");
            String text = InputValidator.required(request.getParameter("text"), "Текст предложения", 10, 2000);
            bidService.submit(taskId, executor, price, deadline, text);
            SessionHelper.flashMessage(request, "Отклик отправлен");
        } catch (IncorrectDataException e) {
            SessionHelper.flashError(request, e.getMessage());
        }
        return CommandResult.redirect("/controller?command=task&id=" + taskId);
    }
}
