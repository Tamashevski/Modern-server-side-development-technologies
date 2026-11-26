<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Вход – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <section class="card card--narrow">
        <h1>Вход</h1>
        <form method="post" action="${pageContext.request.contextPath}/controller" class="form">
            <input type="hidden" name="command" value="login">
            <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
            <label>Логин
                <input type="text" name="login" value="<c:out value="${param.login}"/>" required autofocus>
            </label>
            <label>Пароль
                <input type="password" name="password" required>
            </label>
            <button type="submit" class="btn btn--wide">Войти</button>
        </form>
        <p class="muted">Нет аккаунта? <a href="<c:url value="/controller?command=register_page"/>">Зарегистрируйтесь</a></p>
        <p class="hint">Демо: admin, anna, oleg, sergey, andrey — пароль Demo12345</p>
    </section>
</main>
</body>
</html>
