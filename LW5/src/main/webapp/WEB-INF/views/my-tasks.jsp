<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Мои задачи – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <div class="page-head">
        <h1>Мои задачи</h1>
        <a class="btn" href="<c:url value="/controller?command=new_task"/>">Создать задачу</a>
    </div>
    <c:choose>
        <c:when test="${empty tasks}">
            <p class="empty">У вас пока нет задач.</p>
        </c:when>
        <c:otherwise>
            <table class="table">
                <thead>
                <tr><th>Задача</th><th>Категория</th><th>Бюджет</th><th>Срок</th><th>Откликов</th><th>Состояние</th><th></th></tr>
                </thead>
                <tbody>
                <c:forEach var="t" items="${tasks}">
                    <tr>
                        <td><a href="<c:url value="/controller?command=task&id=${t.id}"/>"><c:out value="${t.title}"/></a>
                            <c:if test="${t.status == 'DRAFT' && not empty t.moderationComment}">
                                <div class="small error">Возвращена: <c:out value="${t.moderationComment}"/></div>
                            </c:if>
                        </td>
                        <td><c:out value="${t.categoryName}"/></td>
                        <td class="nowrap">${t.budget} BYN</td>
                        <td class="nowrap">${t.deadlineText}</td>
                        <td>${t.bidsCount}</td>
                        <td><span class="status status--${t.status}">${t.status.title}</span></td>
                        <td class="actions">
                            <c:if test="${t.status == 'DRAFT'}">
                                <form method="post" action="${pageContext.request.contextPath}/controller" class="inline">
                                    <input type="hidden" name="command" value="resubmit_task">
                                    <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
                                    <input type="hidden" name="id" value="${t.id}">
                                    <button type="submit" class="btn btn--small">На модерацию</button>
                                </form>
                            </c:if>
                            <c:if test="${t.status == 'IN_PROGRESS'}">
                                <form method="post" action="${pageContext.request.contextPath}/controller" class="inline">
                                    <input type="hidden" name="command" value="complete_task">
                                    <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
                                    <input type="hidden" name="id" value="${t.id}">
                                    <button type="submit" class="btn btn--small">Выполнена</button>
                                </form>
                            </c:if>
                            <c:if test="${t.status == 'DRAFT' || t.status == 'PENDING_MODERATION' || t.status == 'PUBLISHED'}">
                                <form method="post" action="${pageContext.request.contextPath}/controller" class="inline"
                                      onsubmit="return confirm('Отменить задачу?')">
                                    <input type="hidden" name="command" value="cancel_task">
                                    <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
                                    <input type="hidden" name="id" value="${t.id}">
                                    <button type="submit" class="btn btn--small btn--ghost">Отменить</button>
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
