package by.khaltura.lab5.command.bid;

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

// Заказчик выбирает исполнителя: отклик принимается, остальные отклоняются, задача уходит в работу
public class SelectBidCommand implements Command {

    private final BidService bidService = new BidService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response)
            throws ServiceException, IncorrectDataException {
        User customer = SessionHelper.requireCustomer(request);
        int taskId = InputValidator.id(request.getParameter("taskId"));
        try {
            bidService.select(InputValidator.id(request.getParameter("bidId")), customer);
            SessionHelper.flashMessage(request, "Исполнитель выбран, задача переведена в работу");
        } catch (IncorrectDataException e) {
            SessionHelper.flashError(request, e.getMessage());
        }
        return CommandResult.redirect("/controller?command=task&id=" + taskId);
    }
}
