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

public class CancelBidCommand implements Command {

    private final BidService bidService = new BidService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        User executor = SessionHelper.requireExecutor(request);
        try {
            bidService.cancel(InputValidator.id(request.getParameter("id")), executor);
            SessionHelper.flashMessage(request, "Отклик отозван");
        } catch (IncorrectDataException e) {
            SessionHelper.flashError(request, e.getMessage());
        }
        return CommandResult.redirectToCommand("my_bids");
    }
}
