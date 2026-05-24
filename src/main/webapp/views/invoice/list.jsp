<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Hóa đơn - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Quản lý Hóa đơn" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-receipt-cutoff me-2" style="color: var(--warning);"></i>
                    Danh sách Hóa đơn
                </h1>
                <a href="${pageContext.request.contextPath}/invoices?action=add" class="btn btn-primary">
                    <i class="bi bi-plus-lg"></i> Tạo hóa đơn
                </a>
            </div>

            <div class="card fade-in-up">
                <div class="card-body p-0">
                    <div class="table-wrapper">
                        <table class="table table-hover">
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>MSSV</th>
                                    <th>Sinh viên</th>
                                    <th>Phòng</th>
                                    <th class="text-end">Tiền phòng</th>
                                    <th class="text-end">Tiền điện</th>
                                    <th class="text-end">Tiền nước</th>
                                    <th class="text-end">Tổng tiền</th>
                                    <th>Trạng thái</th>
                                    <th>Ngày lập</th>
                                    <th class="text-center">Thao tác</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty invoices}">
                                        <c:forEach var="inv" items="${invoices}" varStatus="loop">
                                            <tr>
                                                <td>${loop.index + 1}</td>
                                                <td><strong>${inv.studentId}</strong></td>
                                                <td>${inv.studentName}</td>
                                                <td><span class="badge-status active-badge">${inv.roomId}</span></td>
                                                <td class="text-end">
                                                    <fmt:formatNumber value="${inv.roomFee}" type="number" groupingUsed="true"/>
                                                </td>
                                                <td class="text-end">
                                                    <fmt:formatNumber value="${inv.electricFee}" type="number" groupingUsed="true"/>
                                                </td>
                                                <td class="text-end">
                                                    <fmt:formatNumber value="${inv.waterFee}" type="number" groupingUsed="true"/>
                                                </td>
                                                <td class="text-end">
                                                    <strong style="color: var(--primary);">
                                                        <fmt:formatNumber value="${inv.totalAmount}" type="number" groupingUsed="true"/> đ
                                                    </strong>
                                                </td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${inv.paymentStatus == 'DA_THANH_TOAN'}">
                                                            <span class="badge-status paid">Đã thanh toán</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="badge-status unpaid">Chưa thanh toán</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td><fmt:formatDate value="${inv.invoiceDate}" pattern="dd/MM/yyyy"/></td>
                                                <td class="text-center">
                                                    <c:if test="${inv.paymentStatus == 'CHUA_THANH_TOAN'}">
                                                        <a href="${pageContext.request.contextPath}/invoices?action=pay&id=${inv.id}"
                                                           class="btn btn-action btn-success" title="Thanh toán">
                                                            <i class="bi bi-check-lg"></i>
                                                        </a>
                                                    </c:if>
                                                    <a href="${pageContext.request.contextPath}/invoices?action=edit&id=${inv.id}"
                                                       class="btn btn-action btn-warning" title="Sửa">
                                                        <i class="bi bi-pencil-fill"></i>
                                                    </a>
                                                    <a href="${pageContext.request.contextPath}/invoices?action=delete&id=${inv.id}"
                                                       class="btn btn-action btn-danger btn-delete"
                                                       data-name="hóa đơn #${inv.id}" title="Xóa">
                                                        <i class="bi bi-trash-fill"></i>
                                                    </a>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr>
                                            <td colspan="11">
                                                <div class="empty-state">
                                                    <i class="bi bi-receipt"></i>
                                                    <p>Chưa có hóa đơn nào</p>
                                                </div>
                                            </td>
                                        </tr>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>

        <%@ include file="/includes/footer.jsp" %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
