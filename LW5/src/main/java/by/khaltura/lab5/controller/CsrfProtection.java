package by.khaltura.lab5.controller;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.nio.charset.StandardCharsets;
import java.util.HexFormat;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import by.khaltura.lab5.command.session.SessionAttribute;

// Защита от подделки межсайтовых запросов (CSRF). В сессии хранится случайный токен,
// каждая POST-форма передаёт его скрытым полем csrf. Чужой сайт не знает токена,
// поэтому не может отправить форму от имени вошедшего пользователя
public final class CsrfProtection {

    public static final String PARAMETER = "csrf";
    private static final SecureRandom RANDOM = new SecureRandom();

    private CsrfProtection() {
    }

    public static void newToken(HttpSession session) {
        byte[] bytes = new byte[32];
        RANDOM.nextBytes(bytes);
        session.setAttribute(SessionAttribute.CSRF_TOKEN, HexFormat.of().formatHex(bytes));
    }

    // Токен создаётся при первом обращении, чтобы он был уже на странице входа
    public static void ensureToken(HttpServletRequest request) {
        HttpSession session = request.getSession(true);
        if (session.getAttribute(SessionAttribute.CSRF_TOKEN) == null) {
            newToken(session);
        }
    }

    public static boolean isValid(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return false;
        }
        Object expected = session.getAttribute(SessionAttribute.CSRF_TOKEN);
        String actual = request.getParameter(PARAMETER);
        return expected != null && actual != null && MessageDigest.isEqual(
                expected.toString().getBytes(StandardCharsets.UTF_8), actual.getBytes(StandardCharsets.UTF_8));
    }
}
