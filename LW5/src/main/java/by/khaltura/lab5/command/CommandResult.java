package by.khaltura.lab5.command;

import by.khaltura.lab5.util.pages.Page;

public class CommandResult {

    public enum NavigationType { FORWARD, REDIRECT }

    private final String page;
    private final NavigationType navigationType;

    private CommandResult(String page, NavigationType navigationType) {
        this.page = page;
        this.navigationType = navigationType;
    }

    public static CommandResult forward(Page page) {
        return new CommandResult(page.getPage(), NavigationType.FORWARD);
    }

    public static CommandResult redirect(String commandUrl) {
        return new CommandResult(commandUrl, NavigationType.REDIRECT);
    }

    public static CommandResult redirectToCommand(String command) {
        return redirect("/controller?command=" + command);
    }

    public String getPage() {
        return page;
    }

    public boolean isRedirect() {
        return navigationType == NavigationType.REDIRECT;
    }
}
