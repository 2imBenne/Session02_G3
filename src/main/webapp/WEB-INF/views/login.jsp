<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Dang nhap</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        .card { width: 340px; border: 1px solid #ddd; border-radius: 8px; padding: 16px; }
        .field { margin-bottom: 10px; }
        .error { color: #b00020; margin-bottom: 12px; }
        button { padding: 8px 14px; cursor: pointer; }
    </style>
</head>
<body>
<c:set var="ctx" value="${pageContext.request.contextPath}" scope="page" />

<h2>He thong quan ly don hang</h2>
<div class="card">
    <h3>Dang nhap</h3>

    <c:if test="${not empty requestScope.loginError}">
        <div class="error">${requestScope.loginError}</div>
    </c:if>

    <form method="post" action="${pageScope.ctx}/login">
        <div class="field">
            <label for="username">Username</label><br/>
            <input id="username" type="text" name="username" required />
        </div>
        <div class="field">
            <label for="password">Password</label><br/>
            <input id="password" type="password" name="password" required />
        </div>
        <button type="submit">Dang nhap</button>
    </form>
</div>
</body>
</html>
