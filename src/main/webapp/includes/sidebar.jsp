<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!-- Sidebar -->
<nav class="sidebar" id="sidebar">
    <!-- Brand -->
    <div class="sidebar-brand">
        <div class="sidebar-brand-icon">
            <i class="bi bi-building"></i>
        </div>
        <div class="sidebar-brand-text">
            KTX Manager
            <small>Quản lý ký túc xá</small>
        </div>
    </div>

    <!-- Navigation -->
    <ul class="sidebar-nav">
        <li class="sidebar-heading">TỔNG QUAN</li>

        <c:choose>
            <c:when test="${sessionScope.role == 'SINHVIEN'}">
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/portal/dashboard">
                        <i class="bi bi-grid-1x2-fill"></i>
                        <span>Dashboard Sinh Viên</span>
                    </a>
                </li>
                
                <li class="sidebar-heading">CHỨC NĂNG</li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/portal/profile">
                        <i class="bi bi-person-badge-fill"></i>
                        <span>Thông tin cá nhân</span>
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/portal/room">
                        <i class="bi bi-house-door-fill"></i>
                        <span>Thông tin phòng</span>
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/portal/invoices">
                        <i class="bi bi-receipt"></i>
                        <span>Hóa đơn</span>
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/portal/maintenance">
                        <i class="bi bi-tools"></i>
                        <span>Yêu cầu sửa chữa</span>
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/portal/notifications">
                        <i class="bi bi-bell-fill"></i>
                        <span>Thông báo</span>
                    </a>
                </li>
            </c:when>
            <c:otherwise>
                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/dashboard">
                        <i class="bi bi-grid-1x2-fill"></i>
                        <span>Dashboard Quản Lý</span>
                    </a>
                </li>

                <li class="sidebar-heading">QUẢN LÝ</li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/students">
                        <i class="bi bi-people-fill"></i>
                        <span>Sinh viên</span>
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/rooms">
                        <i class="bi bi-door-open-fill"></i>
                        <span>Phòng</span>
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/assignments">
                        <i class="bi bi-arrow-left-right"></i>
                        <span>Xếp phòng</span>
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link" href="${pageContext.request.contextPath}/invoices">
                        <i class="bi bi-receipt-cutoff"></i>
                        <span>Hóa đơn</span>
                    </a>
                </li>
            </c:otherwise>
        </c:choose>

        <li class="sidebar-heading">TÀI KHOẢN</li>

        <li class="nav-item">
            <a class="nav-link" href="${pageContext.request.contextPath}/logout">
                <i class="bi bi-box-arrow-left"></i>
                <span>Đăng xuất</span>
            </a>
        </li>
    </ul>
</nav>

<!-- Sidebar Overlay (for mobile) -->
<div class="sidebar-overlay" id="sidebarOverlay"></div>
