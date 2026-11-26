package by.khaltura.lab5.command;

import java.util.Locale;

import by.khaltura.lab5.command.admin.ModerateCommand;
import by.khaltura.lab5.command.admin.ModerationPageCommand;
import by.khaltura.lab5.command.authorization.LoginCommand;
import by.khaltura.lab5.command.authorization.LogoutCommand;
import by.khaltura.lab5.command.authorization.RegisterCommand;
import by.khaltura.lab5.command.authorization.ShowLoginPageCommand;
import by.khaltura.lab5.command.authorization.ShowRegisterPageCommand;
import by.khaltura.lab5.command.bid.CancelBidCommand;
import by.khaltura.lab5.command.bid.MyBidsCommand;
import by.khaltura.lab5.command.bid.SelectBidCommand;
import by.khaltura.lab5.command.bid.SubmitBidCommand;
import by.khaltura.lab5.command.common.WelcomeCommand;
import by.khaltura.lab5.command.task.CancelTaskCommand;
import by.khaltura.lab5.command.task.CompleteTaskCommand;
import by.khaltura.lab5.command.task.CreateTaskCommand;
import by.khaltura.lab5.command.task.MyTasksCommand;
import by.khaltura.lab5.command.task.NewTaskPageCommand;
import by.khaltura.lab5.command.task.ResubmitTaskCommand;
import by.khaltura.lab5.command.task.TaskPageCommand;

public enum CommandType {
    WELCOME(new WelcomeCommand(), false),
    LOGIN_PAGE(new ShowLoginPageCommand(), false),
    LOGIN(new LoginCommand(), true),
    REGISTER_PAGE(new ShowRegisterPageCommand(), false),
    REGISTER(new RegisterCommand(), true),
    LOGOUT(new LogoutCommand(), true),
    TASK(new TaskPageCommand(), false),
    NEW_TASK(new NewTaskPageCommand(), false),
    CREATE_TASK(new CreateTaskCommand(), true),
    MY_TASKS(new MyTasksCommand(), false),
    RESUBMIT_TASK(new ResubmitTaskCommand(), true),
    CANCEL_TASK(new CancelTaskCommand(), true),
    COMPLETE_TASK(new CompleteTaskCommand(), true),
    SUBMIT_BID(new SubmitBidCommand(), true),
    MY_BIDS(new MyBidsCommand(), false),
    CANCEL_BID(new CancelBidCommand(), true),
    SELECT_BID(new SelectBidCommand(), true),
    MODERATION(new ModerationPageCommand(), false),
    MODERATE(new ModerateCommand(), true);

    private final Command command;
    private final boolean postOnly;

    CommandType(Command command, boolean postOnly) {
        this.command = command;
        this.postOnly = postOnly;
    }

    public Command getCommand() {
        return command;
    }

    public boolean isPostOnly() {
        return postOnly;
    }

    public static CommandType of(String name) {
        if (name == null || name.isBlank()) {
            return WELCOME;
        }
        try {
            return valueOf(name.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            return WELCOME;
        }
    }
}
