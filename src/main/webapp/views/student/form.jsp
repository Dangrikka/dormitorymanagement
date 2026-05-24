<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${formAction == 'edit' ? 'Sửa' : 'Thêm'} Sinh viên - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="${formAction == 'edit' ? 'Sửa sinh viên' : 'Thêm sinh viên'}" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-${formAction == 'edit' ? 'pencil-square' : 'person-plus-fill'} me-2"
                       style="color: var(--primary);"></i>
                    ${formAction == 'edit' ? 'Sửa thông tin sinh viên' : 'Thêm sinh viên mới'}
                </h1>
                <a href="${pageContext.request.contextPath}/students" class="btn btn-secondary">
                    <i class="bi bi-arrow-left"></i> Quay lại
                </a>
            </div>

            <div class="card fade-in-up" style="max-width: 800px;">
                <div class="card-body">
                    <form class="needs-validation" method="POST"
                          action="${pageContext.request.contextPath}/students?action=${formAction}" novalidate>

                        <div class="row g-3">
                            <!-- MSSV -->
                            <div class="col-md-6">
                                <label for="studentId" class="form-label">
                                    <i class="bi bi-hash me-1"></i>MSSV <span class="text-danger">*</span>
                                </label>
                                <input type="text" class="form-control" id="studentId" name="studentId"
                                       value="${student.studentId}" required
                                       ${formAction == 'edit' ? 'readonly' : ''}
                                       placeholder="VD: SV001">
                                <div class="invalid-feedback">Vui lòng nhập MSSV!</div>
                            </div>

                            <!-- Họ tên -->
                            <div class="col-md-6">
                                <label for="fullName" class="form-label">
                                    <i class="bi bi-person me-1"></i>Họ tên <span class="text-danger">*</span>
                                </label>
                                <input type="text" class="form-control" id="fullName" name="fullName"
                                       value="${student.fullName}" required placeholder="VD: Nguyễn Văn A">
                                <div class="invalid-feedback">Vui lòng nhập họ tên!</div>
                            </div>

                            <!-- Giới tính -->
                            <div class="col-md-6">
                                <label for="gender" class="form-label">
                                    <i class="bi bi-gender-ambiguous me-1"></i>Giới tính <span class="text-danger">*</span>
                                </label>
                                <select class="form-select" id="gender" name="gender" required>
                                    <option value="" disabled ${empty student.gender ? 'selected' : ''}>-- Chọn --</option>
                                    <option value="Nam" ${student.gender == 'Nam' ? 'selected' : ''}>Nam</option>
                                    <option value="Nu" ${student.gender == 'Nu' ? 'selected' : ''}>Nữ</option>
                                </select>
                                <div class="invalid-feedback">Vui lòng chọn giới tính!</div>
                            </div>

                            <!-- Ngày sinh -->
                            <div class="col-md-6">
                                <label for="birthDate" class="form-label">
                                    <i class="bi bi-calendar3 me-1"></i>Ngày sinh <span class="text-danger">*</span>
                                </label>
                                <input type="date" class="form-control" id="birthDate" name="birthDate"
                                       value="${student.birthDate}" required>
                                <div class="invalid-feedback">Vui lòng chọn ngày sinh!</div>
                            </div>

                            <!-- SĐT -->
                            <div class="col-md-6">
                                <label for="phone" class="form-label">
                                    <i class="bi bi-telephone me-1"></i>Số điện thoại
                                </label>
                                <input type="tel" class="form-control" id="phone" name="phone"
                                       value="${student.phone}" placeholder="VD: 0901234567"
                                       pattern="[0-9]{10,11}">
                                <div class="invalid-feedback">SĐT phải có 10-11 chữ số!</div>
                            </div>

                            <!-- Email -->
                            <div class="col-md-6">
                                <label for="email" class="form-label">
                                    <i class="bi bi-envelope me-1"></i>Email
                                </label>
                                <input type="email" class="form-control" id="email" name="email"
                                       value="${student.email}" placeholder="VD: email@example.com">
                                <div class="invalid-feedback">Email không hợp lệ!</div>
                            </div>

                            <!-- Phòng -->
                            <div class="col-md-6">
                                <label for="roomId" class="form-label">
                                    <i class="bi bi-door-open me-1"></i>Phòng
                                </label>
                                <select class="form-select" id="roomId" name="roomId">
                                    <option value="">-- Chưa xếp phòng --</option>
                                    <c:forEach var="room" items="${rooms}">
                                        <option value="${room.roomId}" ${student.roomId == room.roomId ? 'selected' : ''}>
                                            ${room.roomId} - ${room.roomType} (${room.currentOccupancy}/${room.capacity})
                                        </option>
                                    </c:forEach>
                                </select>
                            </div>
                        </div>

                        <!-- Buttons -->
                        <div class="d-flex gap-2 mt-4">
                            <button type="submit" class="btn btn-primary">
                                <i class="bi bi-check-lg"></i>
                                ${formAction == 'edit' ? 'Cập nhật' : 'Thêm mới'}
                            </button>
                            <a href="${pageContext.request.contextPath}/students" class="btn btn-outline-secondary">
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
