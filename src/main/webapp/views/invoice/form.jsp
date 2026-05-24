<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${formAction == 'edit' ? 'Sửa' : 'Tạo'} Hóa đơn - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="${formAction == 'edit' ? 'Sửa hóa đơn' : 'Tạo hóa đơn'}" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-${formAction == 'edit' ? 'pencil-square' : 'receipt'} me-2"
                       style="color: var(--warning);"></i>
                    ${formAction == 'edit' ? 'Sửa hóa đơn' : 'Tạo hóa đơn mới'}
                </h1>
                <a href="${pageContext.request.contextPath}/invoices" class="btn btn-secondary">
                    <i class="bi bi-arrow-left"></i> Quay lại
                </a>
            </div>

            <div class="card fade-in-up" style="max-width: 800px;">
                <div class="card-body">
                    <form class="needs-validation" method="POST"
                          action="${pageContext.request.contextPath}/invoices?action=${formAction}" novalidate>

                        <c:if test="${formAction == 'edit'}">
                            <input type="hidden" name="invoiceId" value="${invoice.id}">
                        </c:if>

                        <div class="row g-3">
                            <!-- Sinh viên -->
                            <div class="col-md-6">
                                <label for="studentId" class="form-label">
                                    <i class="bi bi-person me-1"></i>Sinh viên <span class="text-danger">*</span>
                                </label>
                                <select class="form-select" id="studentId" name="studentId" required>
                                    <option value="" disabled ${empty invoice.studentId ? 'selected' : ''}>-- Chọn --</option>
                                    <c:forEach var="student" items="${students}">
                                        <option value="${student.studentId}" ${invoice.studentId == student.studentId ? 'selected' : ''}>
                                            ${student.studentId} - ${student.fullName}
                                        </option>
                                    </c:forEach>
                                </select>
                                <div class="invalid-feedback">Vui lòng chọn sinh viên!</div>
                            </div>

                            <!-- Phòng -->
                            <div class="col-md-6">
                                <label for="roomId" class="form-label">
                                    <i class="bi bi-door-open me-1"></i>Phòng <span class="text-danger">*</span>
                                </label>
                                <select class="form-select" id="roomId" name="roomId" required>
                                    <option value="" disabled ${empty invoice.roomId ? 'selected' : ''}>-- Chọn --</option>
                                    <c:forEach var="room" items="${rooms}">
                                        <option value="${room.roomId}" ${invoice.roomId == room.roomId ? 'selected' : ''}>
                                            ${room.roomId} - ${room.roomType}
                                        </option>
                                    </c:forEach>
                                </select>
                                <div class="invalid-feedback">Vui lòng chọn phòng!</div>
                            </div>

                            <!-- Tiền phòng -->
                            <div class="col-md-4">
                                <label for="roomFee" class="form-label">
                                    <i class="bi bi-cash me-1"></i>Tiền phòng (VNĐ) <span class="text-danger">*</span>
                                </label>
                                <input type="number" class="form-control" id="roomFee" name="roomFee"
                                       value="${invoice.roomFee}" required min="0" step="1000" placeholder="500000">
                                <div class="invalid-feedback">Vui lòng nhập tiền phòng!</div>
                            </div>

                            <!-- Tiền điện -->
                            <div class="col-md-4">
                                <label for="electricFee" class="form-label">
                                    <i class="bi bi-lightning me-1"></i>Tiền điện (VNĐ) <span class="text-danger">*</span>
                                </label>
                                <input type="number" class="form-control" id="electricFee" name="electricFee"
                                       value="${invoice.electricFee}" required min="0" step="1000" placeholder="150000">
                                <div class="invalid-feedback">Vui lòng nhập tiền điện!</div>
                            </div>

                            <!-- Tiền nước -->
                            <div class="col-md-4">
                                <label for="waterFee" class="form-label">
                                    <i class="bi bi-droplet me-1"></i>Tiền nước (VNĐ) <span class="text-danger">*</span>
                                </label>
                                <input type="number" class="form-control" id="waterFee" name="waterFee"
                                       value="${invoice.waterFee}" required min="0" step="1000" placeholder="50000">
                                <div class="invalid-feedback">Vui lòng nhập tiền nước!</div>
                            </div>

                            <!-- Tổng tiền (tự tính) -->
                            <div class="col-12">
                                <div class="alert alert-info d-flex align-items-center">
                                    <i class="bi bi-calculator me-2" style="font-size: 20px;"></i>
                                    <div>
                                        <strong>Tổng tiền:</strong>
                                        <span id="totalAmount" style="font-size: 18px; font-weight: 800; color: var(--primary);">0 đ</span>
                                    </div>
                                </div>
                            </div>

                            <!-- Trạng thái -->
                            <div class="col-md-4">
                                <label for="paymentStatus" class="form-label">
                                    <i class="bi bi-credit-card me-1"></i>Trạng thái
                                </label>
                                <select class="form-select" id="paymentStatus" name="paymentStatus">
                                    <option value="CHUA_THANH_TOAN"
                                        ${invoice.paymentStatus == 'CHUA_THANH_TOAN' || empty invoice.paymentStatus ? 'selected' : ''}>
                                        Chưa thanh toán
                                    </option>
                                    <option value="DA_THANH_TOAN"
                                        ${invoice.paymentStatus == 'DA_THANH_TOAN' ? 'selected' : ''}>
                                        Đã thanh toán
                                    </option>
                                </select>
                            </div>

                            <!-- Ngày lập -->
                            <div class="col-md-4">
                                <label for="invoiceDate" class="form-label">
                                    <i class="bi bi-calendar3 me-1"></i>Ngày lập <span class="text-danger">*</span>
                                </label>
                                <input type="date" class="form-control" id="invoiceDate" name="invoiceDate"
                                       value="${invoice.invoiceDate}" required>
                                <div class="invalid-feedback">Vui lòng chọn ngày lập!</div>
                            </div>

                            <!-- Hạn thanh toán -->
                            <div class="col-md-4">
                                <label for="dueDate" class="form-label">
                                    <i class="bi bi-calendar-check me-1"></i>Hạn thanh toán <span class="text-danger">*</span>
                                </label>
                                <input type="date" class="form-control" id="dueDate" name="dueDate"
                                       value="${invoice.dueDate}" required>
                                <div class="invalid-feedback">Vui lòng chọn hạn thanh toán!</div>
                            </div>
                        </div>

                        <div class="d-flex gap-2 mt-4">
                            <button type="submit" class="btn btn-primary">
                                <i class="bi bi-check-lg"></i>
                                ${formAction == 'edit' ? 'Cập nhật' : 'Tạo hóa đơn'}
                            </button>
                            <a href="${pageContext.request.contextPath}/invoices" class="btn btn-outline-secondary">
                                <i class="bi bi-x-lg"></i> Hủy
                            </a>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <%@ include file="/includes/footer.jsp" %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
