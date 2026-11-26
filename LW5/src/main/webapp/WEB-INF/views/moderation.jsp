<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Модерация – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <h1>Модерация задач</h1>
    <c:if test="${empty tasks}">
        <p class="empty">Очередь модерации пуста.</p>
    </c:if>
    <c:forEach var="t" items="${tasks}">
        <article class="card">
            <div class="task-card__top">
                <span class="tag"><c:out value="${t.categoryName}"/></span>
                <span class="price">${t.budget} BYN</span>
            </div>
            <h2><c:out value="${t.title}"/></h2>
            <p class="description"><c:out value="${t.description}"/></p>
            <p class="muted">Заказчик: <c:out value="${t.customerName}"/> · <c:out value="${t.location}" default="без адреса"/>
                · до ${t.deadlineText} · создана ${t.createdAtText}</p>
            <form method="post" action="${pageContext.request.contextPath}/controller" class="form form--row">
                <input type="hidden" name="command" value="moderate">
                <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
                <input type="hidden" name="id" value="${t.id}">
                <label class="wide">Комментарий (обязателен при возврате)
                    <input type="text" name="comment" maxlength="1000">
                </label>
                <button type="submit" name="decision" value="approve" class="btn">Опубликовать</button>
                <button type="submit" name="decision" value="reject" class="btn btn--ghost">Вернуть на доработку</button>
            </form>
        </article>
    </c:forEach>
</main>
</body>
</html>
