<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - KTX Manager</title>
    <meta name="description" content="Bảng điều khiển quản lý ký túc xá sinh viên">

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
            <jsp:param name="pageTitle" value="Dashboard" />
        </jsp:include>

        <div class="content-wrapper">
            <!-- Page Header -->
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-grid-1x2-fill me-2" style="color: var(--primary);"></i>
                    Tổng quan hệ thống
                </h1>
                <span class="text-muted">
                    <i class="bi bi-calendar3 me-1"></i>
                    <jsp:useBean id="now" class="java.util.Date" />
                    <fmt:formatDate value="${now}" pattern="dd/MM/yyyy" />
                </span>
            </div>

            <!-- Stat Cards -->
            <div class="row g-4 mb-4">
                <div class="col-xl-3 col-md-6 fade-in-up delay-1">
                    <div class="stat-card primary">
                        <div class="stat-icon"><i class="bi bi-people-fill"></i></div>
                        <div class="stat-value">${totalStudents}</div>
                        <div class="stat-label">Tổng sinh viên</div>
                    </div>
                </div>
                <div class="col-xl-3 col-md-6 fade-in-up delay-2">
                    <div class="stat-card success">
                        <div class="stat-icon"><i class="bi bi-door-open-fill"></i></div>
                        <div class="stat-value">${totalRooms}</div>
                        <div class="stat-label">Tổng phòng</div>
                    </div>
                </div>
                <div class="col-xl-3 col-md-6 fade-in-up delay-3">
                    <div class="stat-card info">
                        <div class="stat-icon"><i class="bi bi-check-circle-fill"></i></div>
                        <div class="stat-value">${availableRooms}</div>
                        <div class="stat-label">Phòng còn trống</div>
                    </div>
                </div>
                <div class="col-xl-3 col-md-6 fade-in-up delay-4">
                    <div class="stat-card warning">
                        <div class="stat-icon"><i class="bi bi-exclamation-triangle-fill"></i></div>
                        <div class="stat-value">${unpaidInvoices}</div>
                        <div class="stat-label">Chưa thanh toán</div>
                    </div>
                </div>
            </div>

            <!-- Charts Row -->
            <div class="row g-4 mb-4">
                <!-- Revenue Chart -->
                <div class="col-lg-8 fade-in-up delay-2">
                    <div class="card">
                        <div class="card-header">
                            <h6><i class="bi bi-bar-chart-fill me-2" style="color: var(--primary);"></i>Doanh thu theo tháng</h6>
                        </div>
                        <div class="card-body">
                            <div class="chart-container">
                                <canvas id="revenueChart"></canvas>
                            </div>
                        </div>
                    </div>
                </div>

                <!-- Room Status Chart -->
                <div class="col-lg-4 fade-in-up delay-3">
                    <div class="card">
                        <div class="card-header">
                            <h6><i class="bi bi-pie-chart-fill me-2" style="color: var(--success);"></i>Trạng thái phòng</h6>
                        </div>
                        <div class="card-body">
                            <div class="chart-container">
                                <canvas id="roomChart"></canvas>
                            </div>
                        </div>
                    </div>
                </div>
            </div>

            <!-- Quick Stats -->
            <div class="row g-4">
                <div class="col-md-6 fade-in-up delay-3">
                    <div class="card">
                        <div class="card-header">
                            <h6><i class="bi bi-cash-stack me-2" style="color: var(--success);"></i>Tổng doanh thu</h6>
                        </div>
                        <div class="card-body text-center">
                            <h2 class="mb-0" style="color: var(--success); font-weight: 800;">
                                <fmt:formatNumber value="${totalRevenue}" type="number" groupingUsed="true"/> đ
                            </h2>
                            <p class="text-muted mt-2 mb-0">Tổng tiền đã thu</p>
                        </div>
                    </div>
                </div>
                <div class="col-md-6 fade-in-up delay-4">
                    <div class="card">
                        <div class="card-header">
                            <h6><i class="bi bi-building me-2" style="color: var(--info);"></i>Tình trạng phòng</h6>
                        </div>
                        <div class="card-body">
                            <div class="d-flex justify-content-around text-center">
                                <div>
                                    <h3 style="color: var(--success); font-weight: 800;">${availableRooms}</h3>
                                    <small class="text-muted">Còn chỗ</small>
                                </div>
                                <div style="width: 1px; background: #e2e8f0;"></div>
                                <div>
                                    <h3 style="color: var(--danger); font-weight: 800;">${fullRooms}</h3>
                                    <small class="text-muted">Đã đầy</small>
                                </div>
                                <div style="width: 1px; background: #e2e8f0;"></div>
                                <div>
                                    <h3 style="color: var(--primary); font-weight: 800;">${totalRooms}</h3>
                                    <small class="text-muted">Tổng cộng</small>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>

        <%@ include file="/includes/footer.jsp" %>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <!-- Chart.js -->
    <script src="https://cdn.jsdelivr.net/npm/chart.js@4.4.1/dist/chart.umd.min.js"></script>
    <!-- Custom JS -->
    <script src="${pageContext.request.contextPath}/js/main.js"></script>

    <script>
        // Khởi tạo biểu đồ dashboard
        document.addEventListener('DOMContentLoaded', function() {
            var monthLabels = ${monthLabels};
            var monthData = ${monthData};
            var availableRooms = ${availableRooms};
            var fullRooms = ${fullRooms};
            initDashboardCharts(monthLabels, monthData, availableRooms, fullRooms);
        });
    </script>
</body>
</html>
