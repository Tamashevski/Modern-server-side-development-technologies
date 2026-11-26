<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Регистрация – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <section class="card card--narrow">
        <h1>Регистрация</h1>
        <form method="post" action="${pageContext.request.contextPath}/controller" class="form">
            <input type="hidden" name="command" value="register">
            <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
            <label>Логин
                <input type="text" name="login" value="<c:out value="${param.login}"/>" pattern="[a-zA-Z0-9_]{3,30}"
                       title="3–30 символов: латинские буквы, цифры, _" required>
            </label>
            <label>Пароль
                <input type="password" name="password" minlength="8" maxlength="72" required>
            </label>
            <label>Повторите пароль
                <input type="password" name="passwordRepeat" minlength="8" maxlength="72" required>
            </label>
            <label>ФИО
                <input type="text" name="fullName" value="<c:out value="${param.fullName}"/>" minlength="3" maxlength="100" required>
            </label>
            <label>Телефон
                <input type="tel" name="phone" value="<c:out value="${param.phone}"/>" placeholder="+375 29 123-45-67" required>
            </label>
            <fieldset>
                <legend>Роль</legend>
                <c:forEach var="r" items="${roles}">
                    <label class="radio">
                        <input type="radio" name="role" value="${r}" ${param.role == r.name() || (empty param.role && r.name() == 'CUSTOMER') ? 'checked' : ''}>
                        <c:out value="${r.title}"/>
                    </label>
                </c:forEach>
            </fieldset>
            <button type="submit" class="btn btn--wide">Зарегистрироваться</button>
        </form>
        <p class="muted">Уже есть аккаунт? <a href="<c:url value="/controller?command=login_page"/>">Войти</a></p>
    </section>
</main>
</body>
</html>
