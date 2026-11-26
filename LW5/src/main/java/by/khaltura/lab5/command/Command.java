package by.khaltura.lab5.command;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.ServiceException;

public interface Command {

    CommandResult execute(HttpServletRequest request, HttpServletResponse response)
            throws ServiceException, IncorrectDataException, ServletException, IOException;
}
