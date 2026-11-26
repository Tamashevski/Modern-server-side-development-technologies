package by.khaltura.lab5.repository.specification;

import java.util.Arrays;
import java.util.List;

// Поиск пользователя по логину (вход, проверка занятости логина)
public class UserByLogin implements Parameter {

    private final String login;

    public UserByLogin(String login) {
        this.login = login;
    }

    @Override
    public List<Object> getParameters() {
        return Arrays.asList(login);
    }
}
