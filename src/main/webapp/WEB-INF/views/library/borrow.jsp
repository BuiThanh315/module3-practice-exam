<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>

<main class="page">
    <h1 class="borrow-title">Mượn Sách</h1>

    <c:if test="${not empty error}">
        <div class="error">${error}</div>
    </c:if>

    <form class="borrow-form" method="post" action="${pageContext.request.contextPath}/borrow">
        <input type="hidden" name="bookId" value="${book.id}">

        <div class="form-row">
            <label>Mã mượn sách:</label>
            <input name="borrowCode" value="${param.borrowCode}" placeholder="MS-0001" maxlength="20" required>
        </div>

        <div class="form-row">
            <label>Tên sách:</label>
            <input value="${book.name}" disabled>
        </div>

        <div class="form-row">
            <label>Tên học sinh:</label>
            <select name="studentId" required>
                <option value="">-- Chọn học sinh --</option>
                <c:forEach var="student" items="${students}">
                    <option value="${student.id}" ${param.studentId == student.id ? 'selected' : ''}>
                        ${student.fullName} - ${student.className}
                    </option>
                </c:forEach>
            </select>
        </div>

        <div class="form-row">
            <label>Ngày mượn sách:</label>
            <input value="${borrowDateText}" disabled>
        </div>

        <div class="form-row">
            <label>Ngày trả sách:</label>
            <span class="date-cell">
                <input name="returnDate" value="${param.returnDate}" placeholder="dd/MM/yyyy" required>
                <span class="calendar-icon">▦</span>
            </span>
        </div>

        <div class="borrow-actions">
            <button type="submit">Mượn sách</button>
            <a class="btn secondary" href="${pageContext.request.contextPath}/books"
               onclick="return confirm('Bạn có chắc muốn hủy mượn sách?')">Hủy</a>
        </div>
    </form>
</main>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
