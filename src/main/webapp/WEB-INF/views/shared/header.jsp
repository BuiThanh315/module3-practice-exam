<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý thư viện</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/app.css">
</head>
<body>
<header class="topbar">
    <a class="brand" href="${pageContext.request.contextPath}/books">Quản lý thư viện</a>
    <nav class="nav">
        <a href="${pageContext.request.contextPath}/books">Danh sách sách</a>
        <a href="${pageContext.request.contextPath}/borrowed">Sách đang mượn</a>
    </nav>
</header>
<c:if test="${not empty sessionScope.flash}">
    <main class="page page-flash">
        <div class="flash">${sessionScope.flash}</div>
        <c:remove var="flash" scope="session"/>
    </main>
</c:if>
