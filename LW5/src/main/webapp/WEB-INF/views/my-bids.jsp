<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Мои отклики – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <h1>Мои отклики</h1>
    <c:choose>
        <c:when test="${empty bids}">
            <p class="empty">Вы ещё не откликались на задачи. <a href="<c:url value="/controller?command=welcome"/>">Перейти к ленте</a></p>
        </c:when>
        <c:otherwise>
            <table class="table">
                <thead>
                <tr><th>Задача</th><th>Цена</th><th>Срок</th><th>Предложение</th><th>Состояние</th><th></th></tr>
                </thead>
                <tbody>
                <c:forEach var="b" items="${bids}">
                    <tr>
                        <td><a href="<c:url value="/controller?command=task&id=${b.taskId}"/>"><c:out value="${b.taskTitle}"/></a></td>
                        <td class="nowrap">${b.price} BYN</td>
                        <td class="nowrap">${b.deadlineText}</td>
                        <td><c:out value="${b.text}"/></td>
                        <td><span class="status status--${b.status}">${b.status.title}</span></td>
                        <td class="actions">
                            <c:if test="${b.status == 'PENDING'}">
                                <form method="post" action="${pageContext.request.contextPath}/controller" class="inline">
                                    <input type="hidden" name="command" value="cancel_bid">
                                    <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
                                    <input type="hidden" name="id" value="${b.id}">
                                    <button type="submit" class="btn btn--small btn--ghost">Отозвать</button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</main>
</body>
</html>
