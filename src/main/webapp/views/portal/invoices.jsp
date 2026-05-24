<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Hóa đơn - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Hóa đơn thanh toán" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="card border-0 shadow-sm fade-in-up">
                <div class="card-header bg-white border-0 pt-4 pb-0 d-flex justify-content-between align-items-center">
                    <h5 class="mb-0">Lịch sử hóa đơn</h5>
                </div>
                <div class="card-body p-4">
                    <c:choose>
                        <c:when test="${empty invoices}">
                            <div class="text-center py-4 text-muted">
                                <i class="bi bi-receipt mb-2" style="font-size: 3rem;"></i>
                                <p>Bạn chưa có hóa đơn nào.</p>
                            </div>
                        </c:when>
                        <c:otherwise>
                            <div class="table-responsive">
                                <table class="table table-hover align-middle">
                                    <thead class="table-light">
                                        <tr>
                                            <th>Mã HĐ</th>
                                            <th>Tháng</th>
                                            <th>Tiền phòng</th>
                                            <th>Điện + Nước</th>
                                            <th>Tổng cộng</th>
                                            <th>Hạn nộp</th>
                                            <th>Trạng thái</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        <c:forEach var="invoice" items="${invoices}">
                                            <tr>
                                                <td class="fw-bold">#${invoice.id}</td>
                                                <td><fmt:formatDate value="${invoice.invoiceDate}" pattern="MM/yyyy"/></td>
                                                <td><fmt:formatNumber value="${invoice.roomFee}" pattern="#,###"/> đ</td>
                                                <td><fmt:formatNumber value="${invoice.electricFee + invoice.waterFee}" pattern="#,###"/> đ</td>
                                                <td class="fw-bold text-danger"><fmt:formatNumber value="${invoice.totalAmount}" pattern="#,###"/> đ</td>
                                                <td><fmt:formatDate value="${invoice.dueDate}" pattern="dd/MM/yyyy"/></td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${invoice.paymentStatus == 'DA_THANH_TOAN'}">
                                                            <span class="badge bg-success">Đã thanh toán</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="badge bg-warning text-dark">Chưa thanh toán</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>
    </div>

    <%@ include file="/includes/footer.jsp" %>
</body>
</html>
