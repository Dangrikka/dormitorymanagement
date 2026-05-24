<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${formAction == 'edit' ? 'Sửa' : 'Thêm'} Phòng - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="${formAction == 'edit' ? 'Sửa phòng' : 'Thêm phòng'}" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-${formAction == 'edit' ? 'pencil-square' : 'plus-circle-fill'} me-2"
                       style="color: var(--success);"></i>
                    ${formAction == 'edit' ? 'Sửa thông tin phòng' : 'Thêm phòng mới'}
                </h1>
                <a href="${pageContext.request.contextPath}/rooms" class="btn btn-secondary">
                    <i class="bi bi-arrow-left"></i> Quay lại
                </a>
            </div>

            <div class="card fade-in-up" style="max-width: 600px;">
                <div class="card-body">
                    <form class="needs-validation" method="POST"
                          action="${pageContext.request.contextPath}/rooms?action=${formAction}" novalidate>

                        <div class="row g-3">
                            <!-- Mã phòng -->
                            <div class="col-md-6">
                                <label for="roomId" class="form-label">
                                    <i class="bi bi-hash me-1"></i>Mã phòng <span class="text-danger">*</span>
                                </label>
                                <input type="text" class="form-control" id="roomId" name="roomId"
                                       value="${room.roomId}" required
                                       ${formAction == 'edit' ? 'readonly' : ''}
                                       placeholder="VD: P101">
                                <div class="invalid-feedback">Vui lòng nhập mã phòng!</div>
                            </div>

                            <!-- Loại phòng -->
                            <div class="col-md-6">
                                <label for="roomType" class="form-label">
                                    <i class="bi bi-building me-1"></i>Loại phòng <span class="text-danger">*</span>
                                </label>
                                <select class="form-select" id="roomType" name="roomType" required>
                                    <option value="" disabled ${empty room.roomType ? 'selected' : ''}>-- Chọn --</option>
                                    <option value="Phòng thường" ${room.roomType == 'Phòng thường' ? 'selected' : ''}>Phòng thường</option>
                                    <option value="Phòng VIP" ${room.roomType == 'Phòng VIP' ? 'selected' : ''}>Phòng VIP</option>
                                </select>
                                <div class="invalid-feedback">Vui lòng chọn loại phòng!</div>
                            </div>

                            <!-- Sức chứa -->
                            <div class="col-md-6">
                                <label for="capacity" class="form-label">
                                    <i class="bi bi-people me-1"></i>Sức chứa <span class="text-danger">*</span>
                                </label>
                                <input type="number" class="form-control" id="capacity" name="capacity"
                                       value="${room.capacity}" required min="1" max="20" placeholder="VD: 4">
                                <div class="invalid-feedback">Sức chứa từ 1-20!</div>
                            </div>

                            <!-- Giá/tháng -->
                            <div class="col-md-6">
                                <label for="pricePerMonth" class="form-label">
                                    <i class="bi bi-currency-exchange me-1"></i>Giá/tháng (VNĐ) <span class="text-danger">*</span>
                                </label>
                                <input type="number" class="form-control" id="pricePerMonth" name="pricePerMonth"
                                       value="${room.pricePerMonth}" required min="0" step="50000"
                                       placeholder="VD: 500000">
                                <div class="invalid-feedback">Vui lòng nhập giá phòng!</div>
                            </div>
                        </div>

                        <div class="d-flex gap-2 mt-4">
                            <button type="submit" class="btn btn-primary">
                                <i class="bi bi-check-lg"></i>
                                ${formAction == 'edit' ? 'Cập nhật' : 'Thêm mới'}
                            </button>
                            <a href="${pageContext.request.contextPath}/rooms" class="btn btn-outline-secondary">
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
