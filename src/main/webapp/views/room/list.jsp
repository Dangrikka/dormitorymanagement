<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Phòng - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Quản lý Phòng" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-door-open-fill me-2" style="color: var(--success);"></i>
                    Danh sách Phòng
                </h1>
                <a href="${pageContext.request.contextPath}/rooms?action=add" class="btn btn-primary">
                    <i class="bi bi-plus-lg"></i> Thêm phòng
                </a>
            </div>

            <!-- Room Cards Grid -->
            <div class="row g-4 mb-4">
                <c:forEach var="room" items="${rooms}">
                    <div class="col-xl-3 col-lg-4 col-md-6 fade-in-up">
                        <div class="card h-100">
                            <div class="card-body">
                                <div class="d-flex justify-content-between align-items-start mb-3">
                                    <div>
                                        <h5 class="mb-1" style="font-weight: 700; color: var(--dark);">${room.roomId}</h5>
                                        <small class="text-muted">${room.roomType}</small>
                                    </div>
                                    <c:choose>
                                        <c:when test="${room.status == 'CON_CHO'}">
                                            <span class="badge-status available">Còn chỗ</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="badge-status full">Đầy</span>
                                        </c:otherwise>
                                    </c:choose>
                                </div>

                                <!-- Progress bar showing occupancy -->
                                <div class="mb-3">
                                    <div class="d-flex justify-content-between mb-1">
                                        <small class="text-muted">Sức chứa</small>
                                        <small class="fw-bold">${room.currentOccupancy}/${room.capacity}</small>
                                    </div>
                                    <div class="progress" style="height: 8px; border-radius: 4px;">
                                        <c:set var="percent" value="${room.capacity > 0 ? (room.currentOccupancy * 100 / room.capacity) : 0}" />
                                        <div class="progress-bar ${percent >= 100 ? 'bg-danger' : percent >= 75 ? 'bg-warning' : 'bg-success'}"
                                             role="progressbar"
                                             style="width: ${percent}%; border-radius: 4px;"
                                             aria-valuenow="${room.currentOccupancy}"
                                             aria-valuemin="0"
                                             aria-valuemax="${room.capacity}">
                                        </div>
                                    </div>
                                </div>

                                <div class="mb-3">
                                    <small class="text-muted">Giá/tháng:</small>
                                    <span class="fw-bold" style="color: var(--primary);">
                                        <fmt:formatNumber value="${room.pricePerMonth}" type="number" groupingUsed="true"/> đ
                                    </span>
                                </div>

                                <!-- Actions -->
                                <div class="d-flex gap-2">
                                    <a href="${pageContext.request.contextPath}/rooms?action=edit&id=${room.roomId}"
                                       class="btn btn-sm btn-warning flex-fill">
                                        <i class="bi bi-pencil-fill"></i> Sửa
                                    </a>
                                    <a href="${pageContext.request.contextPath}/rooms?action=delete&id=${room.roomId}"
                                       class="btn btn-sm btn-danger btn-delete flex-fill"
                                       data-name="Phòng ${room.roomId}">
                                        <i class="bi bi-trash-fill"></i> Xóa
                                    </a>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:forEach>
            </div>

            <c:if test="${empty rooms}">
                <div class="card">
                    <div class="card-body">
                        <div class="empty-state">
                            <i class="bi bi-door-closed"></i>
                            <p>Chưa có phòng nào</p>
                        </div>
                    </div>
                </div>
            </c:if>
        </div>

        <%@ include file="/includes/footer.jsp" %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
