<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Student Dashboard - KTX Manager</title>
    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <!-- Custom CSS -->
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Trang chủ Sinh viên" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-person-fill me-2" style="color: var(--primary);"></i>
                    Xin chào, ${sessionScope.fullName}!
                </h1>
                <span class="text-muted">
                    <i class="bi bi-calendar3 me-1"></i>
                    <jsp:useBean id="now" class="java.util.Date" />
                    <fmt:formatDate value="${now}" pattern="dd/MM/yyyy" />
                </span>
            </div>

            <div class="row g-4">
                <div class="col-xl-3 col-md-6 fade-in-up delay-1">
                    <a href="${pageContext.request.contextPath}/portal/profile" class="text-decoration-none">
                        <div class="stat-card primary">
                            <div class="stat-icon"><i class="bi bi-person-badge"></i></div>
                            <div class="stat-value">Cá nhân</div>
                            <div class="stat-label">Hồ sơ của bạn</div>
                        </div>
                    </a>
                </div>

                <div class="col-xl-3 col-md-6 fade-in-up delay-2">
                    <a href="${pageContext.request.contextPath}/portal/room" class="text-decoration-none">
                        <div class="stat-card success">
                            <div class="stat-icon"><i class="bi bi-house-door"></i></div>
                            <div class="stat-value">Phòng ở</div>
                            <div class="stat-label">
                                <c:choose>
                                    <c:when test="${not empty sessionScope.student.roomId}">Phòng ${sessionScope.student.roomId}</c:when>
                                    <c:otherwise>Chưa có phòng</c:otherwise>
                                </c:choose>
                            </div>
                        </div>
                    </a>
                </div>

                <div class="col-xl-3 col-md-6 fade-in-up delay-3">
                    <a href="${pageContext.request.contextPath}/portal/invoices" class="text-decoration-none">
                        <div class="stat-card warning">
                            <div class="stat-icon"><i class="bi bi-receipt"></i></div>
                            <div class="stat-value">Hóa đơn</div>
                            <div class="stat-label">Thanh toán phí</div>
                        </div>
                    </a>
                </div>

                <div class="col-xl-3 col-md-6 fade-in-up delay-4">
                    <a href="${pageContext.request.contextPath}/portal/notifications" class="text-decoration-none">
                        <div class="stat-card danger">
                            <div class="stat-icon"><i class="bi bi-bell"></i></div>
                            <div class="stat-value">Thông báo</div>
                            <div class="stat-label">Cập nhật từ BQL</div>
                        </div>
                    </a>
                </div>
            </div>

            <!-- Dashboard Content Welcome -->
            <div class="card mt-4 fade-in-up delay-5 border-0 shadow-sm">
                <div class="card-body p-4 text-center">
                    <img src="https://img.freepik.com/free-vector/modern-college-university-dormitory-interior_107791-2365.jpg" alt="Welcome" class="img-fluid rounded mb-3" style="max-height: 250px; object-fit: cover;">
                    <h3 class="mb-3">Chào mừng bạn đến với Cổng thông tin Sinh viên</h3>
                    <p class="text-muted">Tại đây bạn có thể xem thông tin cá nhân, kiểm tra hóa đơn, xem bạn cùng phòng và gửi các yêu cầu sửa chữa nếu thiết bị trong phòng gặp sự cố.</p>
                </div>
            </div>
        </div>
    </div>

    <%@ include file="/includes/footer.jsp" %>
</body>
</html>
