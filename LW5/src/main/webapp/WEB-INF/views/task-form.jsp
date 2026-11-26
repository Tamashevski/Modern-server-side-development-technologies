<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Новая задача – Халтура</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<%@ include file="fragments/header.jspf" %>
<main class="wrap">
    <section class="card card--narrow">
        <h1>Новая задача</h1>
        <p class="muted">После создания задача отправляется на модерацию и появится в ленте после проверки.</p>
        <form method="post" action="${pageContext.request.contextPath}/controller" class="form">
            <input type="hidden" name="command" value="create_task">
            <input type="hidden" name="csrf" value="${sessionScope.csrfToken}">
            <label>Категория
                <select name="categoryId" required>
                    <option value="">— выберите —</option>
                    <c:forEach var="cat" items="${categories}">
                        <option value="${cat.id}" ${param.categoryId == cat.id ? 'selected' : ''}><c:out value="${cat.name}"/></option>
                    </c:forEach>
                </select>
            </label>
            <label>Заголовок
                <input type="text" name="title" value="<c:out value="${param.title}"/>" minlength="5" maxlength="255" required>
            </label>
            <label>Описание
                <textarea name="description" rows="5" minlength="10" maxlength="5000" required><c:out value="${param.description}"/></textarea>
            </label>
            <div class="form__row">
                <label>Бюджет, BYN
                    <input type="number" name="budget" value="<c:out value="${param.budget}"/>" min="0.01" step="0.01" required>
                </label>
                <label>Срок
                    <input type="date" name="deadline" value="<c:out value="${param.deadline}"/>" min="${minDate}" required>
                </label>
            </div>
            <label>Адрес (необязательно)
                <input type="text" name="location" value="<c:out value="${param.location}"/>" maxlength="255">
            </label>
            <button type="submit" class="btn btn--wide">Отправить на модерацию</button>
        </form>
    </section>
</main>
</body>
</html>
