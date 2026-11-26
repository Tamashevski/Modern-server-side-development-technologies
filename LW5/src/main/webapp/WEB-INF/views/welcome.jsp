<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Лента задач – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <div class="page-head">
        <h1>Лента задач</h1>
        <form method="get" action="${pageContext.request.contextPath}/controller" class="filter">
            <input type="hidden" name="command" value="welcome">
            <select name="category" onchange="this.form.submit()">
                <option value="">Все категории</option>
                <c:forEach var="cat" items="${categories}">
                    <option value="${cat.id}" ${cat.id == selectedCategory ? 'selected' : ''}><c:out value="${cat.name}"/></option>
                </c:forEach>
            </select>
            <noscript><button type="submit" class="btn">Показать</button></noscript>
        </form>
    </div>
    <c:choose>
        <c:when test="${empty tasks}">
            <p class="empty">Открытых задач нет.</p>
        </c:when>
        <c:otherwise>
            <div class="grid">
                <c:forEach var="t" items="${tasks}">
                    <article class="card task-card">
                        <div class="task-card__top">
                            <span class="tag"><c:out value="${t.categoryName}"/></span>
                            <span class="price">${t.budget} BYN</span>
                        </div>
                        <h2><a href="<c:url value="/controller?command=task&id=${t.id}"/>"><c:out value="${t.title}"/></a></h2>
                        <p class="muted"><c:out value="${t.location}" default="Без адреса"/> · до ${t.deadlineText}</p>
                        <p class="task-card__meta">Заказчик: <c:out value="${t.customerName}"/> · откликов: ${t.bidsCount}</p>
                    </article>
                </c:forEach>
            </div>
        </c:otherwise>
    </c:choose>
</main>
</body>
</html>
