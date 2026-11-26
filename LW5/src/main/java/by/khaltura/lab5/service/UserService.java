package by.khaltura.lab5.service;

import java.util.Optional;

import by.khaltura.lab5.exception.IncorrectDataException;
import by.khaltura.lab5.exception.RepositoryException;
import by.khaltura.lab5.exception.ServiceException;
import by.khaltura.lab5.model.Role;
import by.khaltura.lab5.model.User;
import by.khaltura.lab5.repository.SQLHelper;
import by.khaltura.lab5.repository.UserRepository;
import by.khaltura.lab5.repository.specification.UserByLogin;
import by.khaltura.lab5.util.HashPassword;

// Вход и регистрация пользователей
public class UserService {

    private final UserRepository userRepository = new UserRepository();

    // Пользователь ищется по логину, затем пароль проверяется по хэшу с солью.
    // Сравнивать хэш прямо в SQL нельзя: соль у каждого пользователя своя
    public Optional<User> login(String login, String password) throws ServiceException {
        try {
            Optional<User> user = userRepository.queryForSingleResult(SQLHelper.SQL_GET_USER_BY_LOGIN,
                    new UserByLogin(login));
            if (user.isPresent() && HashPassword.check(password, user.get().getPassword())) {
                user.get().setPassword(null);
                return user;
            }
            return Optional.empty();
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка входа", e);
        }
    }

    public boolean isLoginFree(String login) throws ServiceException {
        try {
            return userRepository.queryForSingleResult(SQLHelper.SQL_GET_USER_BY_LOGIN, new UserByLogin(login)).isEmpty();
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка проверки логина", e);
        }
    }

    public User register(String login, String password, String fullName, String phone, Role role)
            throws ServiceException, IncorrectDataException {
        if (role == Role.ADMIN) {
            throw new IncorrectDataException("Недопустимая роль");
        }
        if (!isLoginFree(login)) {
            throw new IncorrectDataException("Логин «" + login + "» уже занят");
        }
        User user = new User(login, HashPassword.getHash(password), fullName, phone, role);
        try {
            Integer id = userRepository.save(user);
            user.setId(id);
            user.setPassword(null);
            return user;
        } catch (RepositoryException e) {
            throw new ServiceException("Ошибка регистрации", e);
        }
    }
}
