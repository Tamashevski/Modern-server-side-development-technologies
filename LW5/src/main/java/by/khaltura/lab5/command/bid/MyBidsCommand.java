package by.khaltura.lab5.command.bid;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.Command;
import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.service.BidService;
import by.khaltura.lab5.util.pages.Page;

public class MyBidsCommand implements Command {

    private final BidService bidService = new BidService();

    @Override
    public CommandResult execute(HttpServletRequest request, HttpServletResponse response) throws ServiceException {
        request.setAttribute(RequestAttribute.BIDS, bidService.byExecutor(SessionHelper.requireExecutor(request)));
        return CommandResult.forward(Page.MY_BIDS_PAGE);
    }
}
