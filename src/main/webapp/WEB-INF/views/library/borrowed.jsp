<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<jsp:include page="/WEB-INF/views/shared/header.jsp"/>

<main class="page">
    <section class="section-head">
        <h1>Thống kê sách đang được mượn</h1>
        <a class="btn secondary" href="${pageContext.request.contextPath}/books">Danh sách sách</a>
    </section>

    <section class="toolbar">
        <form method="get" action="${pageContext.request.contextPath}/borrowed">
            <label>
                Tên sách
                <input name="bookName" value="${bookName}" placeholder="Tìm gần đúng theo tên sách">
            </label>
            <label>
                Tên học sinh
                <input name="studentName" value="${studentName}" placeholder="Tìm gần đúng theo tên học sinh">
            </label>
            <div class="form-actions">
                <button type="submit">Tìm kiếm</button>
                <a class="btn secondary" href="${pageContext.request.contextPath}/borrowed">Xóa lọc</a>
            </div>
        </form>
    </section>

    <c:choose>
        <c:when test="${empty cards}">
            <div class="empty-state">Không có sách nào đang được mượn.</div>
        </c:when>
        <c:otherwise>
            <div class="table-wrap">
                <table>
                    <thead>
                    <tr>
                        <th>Mã mượn</th>
                        <th>Tên sách</th>
                        <th>Học sinh</th>
                        <th>Lớp</th>
                        <th>Ngày mượn</th>
                        <th>Ngày trả</th>
                        <th>Trạng thái</th>
                        <th></th>
                    </tr>
                    </thead>
                    <tbody>
                    <c:forEach var="card" items="${cards}">
                        <tr>
                            <td class="code">${card.borrowCode}</td>
                            <td><strong>${card.bookName}</strong></td>
                            <td>${card.studentName}</td>
                            <td>${card.className}</td>
                            <td>${card.borrowDateText}</td>
                            <td>${card.returnDateText}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${card.borrowing}">
                                        <span class="badge">Đang mượn sách</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge returned">Đã trả</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td class="right">
                                <c:if test="${card.borrowing}">
                                    <form method="post" action="${pageContext.request.contextPath}/return"
                                          onsubmit="return confirm('Trả sách\n\nHọc sinh ${card.studentName} thực hiện trả sách ${card.bookName}.')">
                                        <input type="hidden" name="id" value="${card.id}">
                                        <button type="submit" class="secondary">Trả sách</button>
                                    </form>
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                    </tbody>
                </table>
            </div>
        </c:otherwise>
    </c:choose>
</main>

<jsp:include page="/WEB-INF/views/shared/footer.jsp"/>
