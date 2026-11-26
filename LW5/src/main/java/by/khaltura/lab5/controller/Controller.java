package by.khaltura.lab5.controller;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.command.CommandResult;
import by.khaltura.lab5.command.CommandType;
import by.khaltura.lab5.command.RequestAttribute;
import by.khaltura.lab5.command.session.SessionHelper;
import by.khaltura.lab5.connection.ConnectionPool;
import by.khaltura.lab5.exception.AccessDeniedException;
import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.util.pages.Page;

public class Controller extends HttpServlet {

    private static final Logger logger = Logger.getLogger(Controller.class.getName());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response, false);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response, true);
    }

    private void processRequest(HttpServletRequest request, HttpServletResponse response,
                                boolean post) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        CsrfProtection.ensureToken(request);
        CommandType type = CommandType.of(request.getParameter("command"));
        try {
            if (type.isPostOnly() && !post) {
                redirect(request, response, "welcome");
                return;
            }
            if (post && !CsrfProtection.isValid(request)) {
                logger.warning("POST-запрос без корректного CSRF-токена: " + type);
                SessionHelper.flashError(request, "Сессия устарела, повторите действие");
                redirect(request, response, "welcome");
                return;
            }
            CommandResult result = type.getCommand().execute(request, response);
            if (result.isRedirect()) {
                response.sendRedirect(request.getContextPath() + result.getPage());
            } else {
                request.getRequestDispatcher(result.getPage())
                        .forward(request, response);
            }
        } catch (AccessDeniedException e) {
            SessionHelper.flashError(request, e.getMessage());
            boolean anonymous = SessionHelper.currentUser(request) == null;
            redirect(request, response, anonymous ? "login_page" : "welcome");
        } catch (IncorrectDataException e) {
            forwardToError(request, response, e.getMessage());
        } catch (ServiceException | RuntimeException e) {
            logger.log(Level.SEVERE, "Ошибка выполнения команды " + type, e);
            forwardToError(request, response, "Внутренняя ошибка сервера, попробуйте позже");
        }
    }

    private static void redirect(HttpServletRequest request, HttpServletResponse response,
                                 String command) throws IOException {
        response.sendRedirect(request.getContextPath() + "/controller?command=" + command);
    }

    private void forwardToError(HttpServletRequest request, HttpServletResponse response,
                                String message) throws ServletException, IOException {
        request.setAttribute(RequestAttribute.ERROR_MESSAGE, message);
        request.getRequestDispatcher(Page.ERROR_PAGE.getPage())
                .forward(request, response);
    }

    @Override
    public void destroy() {
        ConnectionPool.shutdown();
        super.destroy();
    }
}
