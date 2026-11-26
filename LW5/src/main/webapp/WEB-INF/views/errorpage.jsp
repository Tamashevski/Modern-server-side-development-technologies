<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" isErrorPage="true" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Ошибка – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <section class="card card--narrow center">
        <h1>Что-то пошло не так</h1>
        <c:choose>
            <c:when test="${not empty requestScope.errorMessage}">
                <p class="muted">Проверьте адрес или вернитесь на главную.</p>
            </c:when>
            <c:when test="${pageContext.errorData.statusCode == 404}">
                <p class="muted">Страница не найдена.</p>
            </c:when>
            <c:otherwise>
                <p class="muted">Внутренняя ошибка сервера. Попробуйте позже.</p>
            </c:otherwise>
        </c:choose>
        <a class="btn" href="<c:url value="/controller?command=welcome"/>">На главную</a>
    </section>
</main>
</body>
</html>
