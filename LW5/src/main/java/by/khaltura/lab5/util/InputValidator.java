package by.khaltura.lab5.util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;

import by.khaltura.lab5.exception.IncorrectDataException;

// Проверка и разбор данных из HTTP-запроса. Все значения приходят строками,
// поэтому здесь они проверяются и приводятся к нужным типам
public final class InputValidator {

    private static final Pattern LOGIN = Pattern.compile("[a-zA-Z0-9_]{3,30}");
    private static final Pattern PHONE = Pattern.compile("\\+?[0-9\\s()-]{7,20}");

    private InputValidator() {
    }

    public static String required(String value, String field, int min, int max) throws IncorrectDataException {
        String v = value == null ? "" : value.trim();
        if (v.length() < min) {
            throw new IncorrectDataException("Поле «" + field + "» – не короче " + min + " символов");
        }
        if (v.length() > max) {
            throw new IncorrectDataException("Поле «" + field + "» – не длиннее " + max + " символов");
        }
        return v;
    }

    public static String optional(String value, int max) throws IncorrectDataException {
        String v = value == null ? "" : value.trim();
        if (v.length() > max) {
            throw new IncorrectDataException("Значение длиннее " + max + " символов");
        }
        return v.isEmpty() ? null : v;
    }

    public static String login(String value) throws IncorrectDataException {
        String v = value == null ? "" : value.trim().toLowerCase();
        if (!LOGIN.matcher(v).matches()) {
            throw new IncorrectDataException("Логин: 3–30 символов, латинские буквы, цифры и «_»");
        }
        return v;
    }

    public static String password(String value) throws IncorrectDataException {
        if (value == null || value.length() < 8 || value.length() > 72) {
            throw new IncorrectDataException("Пароль: от 8 до 72 символов");
        }
        return value;
    }

    public static String phone(String value) throws IncorrectDataException {
        String v = value == null ? "" : value.trim();
        if (!PHONE.matcher(v).matches()) {
            throw new IncorrectDataException("Некорректный номер телефона");
        }
        return v;
    }

    public static int id(String value) throws IncorrectDataException {
        try {
            int id = Integer.parseInt(value == null ? "" : value.trim());
            if (id <= 0) {
                throw new NumberFormatException();
            }
            return id;
        } catch (NumberFormatException e) {
            throw new IncorrectDataException("Некорректный идентификатор");
        }
    }

    public static BigDecimal money(String value, String field) throws IncorrectDataException {
        try {
            BigDecimal amount = new BigDecimal(value == null ? "" : value.trim().replace(',', '.'));
            if (amount.signum() <= 0 || amount.compareTo(new BigDecimal("10000000")) > 0) {
                throw new IncorrectDataException("Поле «" + field + "» – положительное число не больше 10 000 000");
            }
            if (amount.scale() > 2) {
                throw new IncorrectDataException("Поле «" + field + "» – не больше двух знаков после запятой");
            }
            return amount;
        } catch (NumberFormatException e) {
            throw new IncorrectDataException("Поле «" + field + "» – число, например 150 или 99.50");
        }
    }

    public static LocalDate futureDate(String value, String field) throws IncorrectDataException {
        try {
            LocalDate date = LocalDate.parse(value == null ? "" : value.trim());
            if (date.isBefore(LocalDate.now())) {
                throw new IncorrectDataException("Поле «" + field + "» – дата не может быть в прошлом");
            }
            return date;
        } catch (DateTimeParseException e) {
            throw new IncorrectDataException("Поле «" + field + "» – укажите дату");
        }
    }
}
