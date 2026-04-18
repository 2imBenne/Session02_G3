<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Danh sach don hang</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 30px; }
        table { border-collapse: collapse; width: 100%; margin-top: 12px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #f5f5f5; }
        .top-bar { display: flex; justify-content: space-between; align-items: center; }
        .counter { margin-top: 14px; font-weight: 600; }
    </style>
</head>
<body>
<fmt:setLocale value="vi_VN" />
<c:set var="ctx" value="${pageContext.request.contextPath}" scope="page" />

<div class="top-bar">
    <div>
        Xin chao, <strong>${sessionScope.loggedUser}</strong>! Vai tro:
        <strong>${sessionScope.role}</strong>
    </div>
    <a href="${pageScope.ctx}/logout">Dang xuat</a>
</div>

<h3>Danh sach don hang</h3>

<table>
    <thead>
    <tr>
        <th>Ma don</th>
        <th>San pham</th>
        <th>Tong tien</th>
        <th>Ngay dat</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="order" items="${requestScope.orders}">
        <tr>
            <td>${order.orderCode}</td>
            <td>${order.productName}</td>
            <td><fmt:formatNumber value="${order.totalAmount}" type="currency" currencyCode="VND" maxFractionDigits="0"/></td>
            <td><fmt:formatDate value="${order.orderDate}" pattern="dd/MM/yyyy"/></td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<div class="counter">
    Tong luot xem don hang toan he thong: ${applicationScope.totalViewCount}
</div>
</body>
</html>
