<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>

<main class="page">
    <section class="section-head">
        <h1>Danh sách sách trong thư viện</h1>
        <a class="btn secondary" href="${pageContext.request.contextPath}/borrowed">Thống kê sách đang mượn</a>
    </section>

    <div class="table-wrap">
        <table>
            <thead>
            <tr>
                <th>Mã sách</th>
                <th>Tên sách</th>
                <th>Tác giả</th>
                <th>Mô tả</th>
                <th>Số lượng</th>
                <th></th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="book" items="${books}">
                <tr>
                    <td class="code">${book.code}</td>
                    <td><strong>${book.name}</strong></td>
                    <td>${book.author}</td>
                    <td>${book.description}</td>
                    <td>
                        <span class="badge ${book.quantity == 0 ? 'danger' : ''}">${book.quantity}</span>
                    </td>
                    <td class="right">
                        <c:choose>
                            <c:when test="${book.quantity > 0}">
                                <a class="btn" href="${pageContext.request.contextPath}/borrow?bookId=${book.id}">Mượn</a>
                            </c:when>
                            <c:otherwise>
                                <button type="button" class="btn disabled"
                                        onclick="alert('Lỗi !!!!\n\nCuốn sách này tạm thời đã cho mượn hết, vui lòng chọn sách khác')">Mượn</button>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</main>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
