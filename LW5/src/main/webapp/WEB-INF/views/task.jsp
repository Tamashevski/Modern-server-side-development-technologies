<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Задача – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <article class="card">
        <div class="task-card__top">
            <span class="tag"><c:out value="${task.categoryName}"/></span>
            <span class="status status--${task.status}">${task.status.title}</span>
        </div>
        <h1><c:out value="${task.title}"/></h1>
        <p class="description"><c:out value="${task.description}"/></p>
        <dl class="facts">
            <dt>Бюджет</dt><dd>${task.budget} BYN</dd>
            <dt>Срок</dt><dd>до ${task.deadlineText}</dd>
            <dt>Адрес</dt><dd><c:out value="${task.location}" default="не указан"/></dd>
            <dt>Заказчик</dt><dd><c:out value="${task.customerName}"/></dd>
            <dt>Создана</dt><dd>${task.createdAtText}</dd>
            <dt>Откликов</dt><dd>${task.bidsCount}</dd>
        </dl>
        <c:if test="${task.status == 'DRAFT' && not empty task.moderationComment}">
            <div class="alert alert--error">Возвращена модератором: <c:out value="${task.moderationComment}"/></div>
        </c:if>
    </article>

    <%-- Автор задачи и администратор видят все отклики; автор может выбрать исполнителя --%>
    <c:if test="${not empty bids or (not empty sessionScope.user and sessionScope.user.id == task.customerId)}">
        <section class="card">
            <h2>Отклики</h2>
            <c:if test="${empty bids}"><p class="empty">Откликов пока нет.</p></c:if>
            <c:forEach var="b" items="${bids}">
                <div class="bid bid--${b.status}">
                    <div class="bid__head">
                        <strong><c:out value="${b.executorName}"/></strong>
                        <span class="price">${b.price} BYN</span>
                        <span class="muted">до ${b.deadlineText}</span>
                        <span class="status status--${b.status}">${b.status.title}</span>
                    </div>
                    <p><c:out value="${b.text}"/></p>
                    <c:if test="${b.status == 'ACCEPTED'}">
                        <p class="muted">Телефон исполнителя: <c:out value="${b.executorPhone}"/></p>
                    </c:if>
                    <c:if test="${b.status == 'PENDING' && task.status == 'PUBLISHED' && sessionScope.user.id == task.customerId}">
                        <form method="post" action="${pageContext.request.contextPath}/controller" class="inline">
                            <input type="hidden" name="command" value="select_bid">
                            <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
                            <input type="hidden" name="taskId" value="${task.id}">
                            <input type="hidden" name="bidId" value="${b.id}">
                            <button type="submit" class="btn">Выбрать исполнителем</button>
                        </form>
                    </c:if>
                </div>
            </c:forEach>
        </section>
    </c:if>

    <%-- Исполнитель: свой отклик или форма отклика --%>
    <c:if test="${sessionScope.user.executor && sessionScope.user.id != task.customerId}">
        <section class="card">
            <c:choose>
                <c:when test="${not empty ownBid && ownBid.status != 'CANCELLED'}">
                    <h2>Ваш отклик</h2>
                    <p><span class="price">${ownBid.price} BYN</span> · до ${ownBid.deadlineText} ·
                        <span class="status status--${ownBid.status}">${ownBid.status.title}</span></p>
                    <p><c:out value="${ownBid.text}"/></p>
                </c:when>
                <c:when test="${task.status == 'PUBLISHED'}">
                    <h2>Откликнуться</h2>
                    <form method="post" action="${pageContext.request.contextPath}/controller" class="form form--row">
                        <input type="hidden" name="command" value="submit_bid">
                        <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
                        <input type="hidden" name="taskId" value="${task.id}">
                        <label>Ваша цена, BYN
                            <input type="number" name="price" min="0.01" step="0.01" required>
                        </label>
                        <label>Срок выполнения
                            <input type="date" name="deadline" min="${minDate}" required>
                        </label>
                        <label class="wide">Предложение
                            <textarea name="text" rows="3" minlength="10" maxlength="2000" required></textarea>
                        </label>
                        <button type="submit" class="btn">Отправить отклик</button>
                    </form>
                </c:when>
                <c:otherwise>
                    <p class="muted">Задача не принимает отклики.</p>
                </c:otherwise>
            </c:choose>
        </section>
    </c:if>
    <c:if test="${empty sessionScope.user && task.status == 'PUBLISHED'}">
        <p class="muted"><a href="<c:url value="/controller?command=login_page"/>">Войдите</a>, чтобы откликнуться на задачу.</p>
    </c:if>
</main>
</body>
</html>
