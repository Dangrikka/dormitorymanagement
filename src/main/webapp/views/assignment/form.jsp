<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${formAction == 'transfer' ? 'Chuyển phòng' : 'Xếp phòng'} - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="${formAction == 'transfer' ? 'Chuyển phòng' : 'Xếp phòng mới'}" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-${formAction == 'transfer' ? 'arrow-left-right' : 'person-plus-fill'} me-2"
                       style="color: var(--info);"></i>
                    ${formAction == 'transfer' ? 'Chuyển phòng' : 'Xếp phòng mới'}
                </h1>
                <a href="${pageContext.request.contextPath}/assignments" class="btn btn-secondary">
                    <i class="bi bi-arrow-left"></i> Quay lại
                </a>
            </div>

            <div class="card fade-in-up" style="max-width: 600px;">
                <div class="card-body">
                    <c:choose>
                        <%-- Form CHUYỂN PHÒNG --%>
                        <c:when test="${formAction == 'transfer'}">
                            <div class="alert alert-info mb-4">
                                <i class="bi bi-info-circle-fill me-2"></i>
                                Chuyển phòng cho sinh viên <strong>${assignment.studentName}</strong>
                                (${assignment.studentId}) từ phòng <strong>${assignment.roomId}</strong>
                            </div>

                            <form class="needs-validation" method="POST"
                                  action="${pageContext.request.contextPath}/assignments?action=transfer" novalidate>

                                <input type="hidden" name="assignmentId" value="${assignment.id}">

                                <div class="mb-3">
                                    <label for="roomId" class="form-label">
                                        <i class="bi bi-door-open me-1"></i>Phòng mới <span class="text-danger">*</span>
                                    </label>
                                    <select class="form-select" id="roomId" name="roomId" required>
                                        <option value="" disabled selected>-- Chọn phòng mới --</option>
                                        <c:forEach var="room" items="${rooms}">
                                            <c:if test="${room.roomId != assignment.roomId}">
                                                <option value="${room.roomId}">
                                                    ${room.roomId} - ${room.roomType}
                                                    (Còn ${room.capacity - room.currentOccupancy} chỗ)
                                                </option>
                                            </c:if>
                                        </c:forEach>
                                    </select>
                                    <div class="invalid-feedback">Vui lòng chọn phòng mới!</div>
                                </div>

                                <div class="d-flex gap-2 mt-4">
                                    <button type="submit" class="btn btn-primary">
                                        <i class="bi bi-check-lg"></i> Xác nhận chuyển
                                    </button>
                                    <a href="${pageContext.request.contextPath}/assignments" class="btn btn-outline-secondary">
                                        <i class="bi bi-x-lg"></i> Hủy
                                    </a>
                                </div>
                            </form>
                        </c:when>

                        <%-- Form XẾP PHÒNG MỚI --%>
                        <c:otherwise>
                            <form class="needs-validation" method="POST"
                                  action="${pageContext.request.contextPath}/assignments?action=assign" novalidate>

                                <div class="row g-3">
                                    <!-- Sinh viên -->
                                    <div class="col-12">
                                        <label for="studentId" class="form-label">
                                            <i class="bi bi-person me-1"></i>Sinh viên <span class="text-danger">*</span>
                                        </label>
                                        <select class="form-select" id="studentId" name="studentId" required>
                                            <option value="" disabled selected>-- Chọn sinh viên --</option>
                                            <c:forEach var="student" items="${students}">
                                                <option value="${student.studentId}">
                                                    ${student.studentId} - ${student.fullName}
                                                </option>
                                            </c:forEach>
                                        </select>
                                        <div class="invalid-feedback">Vui lòng chọn sinh viên!</div>
                                        <c:if test="${empty students}">
                                            <div class="form-text text-warning">
                                                <i class="bi bi-exclamation-triangle me-1"></i>
                                                Không có sinh viên nào chưa được xếp phòng
                                            </div>
                                        </c:if>
                                    </div>

                                    <!-- Phòng -->
                                    <div class="col-12">
                                        <label for="roomId" class="form-label">
                                            <i class="bi bi-door-open me-1"></i>Phòng <span class="text-danger">*</span>
                                        </label>
                                        <select class="form-select" id="roomId" name="roomId" required>
                                            <option value="" disabled selected>-- Chọn phòng --</option>
                                            <c:forEach var="room" items="${rooms}">
                                                <option value="${room.roomId}">
                                                    ${room.roomId} - ${room.roomType}
                                                    (Còn ${room.capacity - room.currentOccupancy} chỗ)
                                                </option>
                                            </c:forEach>
                                        </select>
                                        <div class="invalid-feedback">Vui lòng chọn phòng!</div>
                                    </div>

                                    <!-- Ngày bắt đầu -->
                                    <div class="col-12">
                                        <label for="startDate" class="form-label">
                                            <i class="bi bi-calendar3 me-1"></i>Ngày bắt đầu <span class="text-danger">*</span>
                                        </label>
                                        <input type="date" class="form-control" id="startDate" name="startDate" required>
                                        <div class="invalid-feedback">Vui lòng chọn ngày!</div>
                                    </div>
                                </div>

                                <div class="d-flex gap-2 mt-4">
                                    <button type="submit" class="btn btn-primary">
                                        <i class="bi bi-check-lg"></i> Xếp phòng
                                    </button>
                                    <a href="${pageContext.request.contextPath}/assignments" class="btn btn-outline-secondary">
                                        <i class="bi bi-x-lg"></i> Hủy
                                    </a>
                                </div>
                            </form>
                        </c:otherwise>
                    </c:choose>
                </div>
            </div>
        </div>

        <%@ include file="/includes/footer.jsp" %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
