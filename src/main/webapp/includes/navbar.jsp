<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>

<!-- Top Navbar -->
<header class="navbar-top">
    <div class="navbar-left">
        <button class="sidebar-toggle" id="sidebarToggle">
            <i class="bi bi-list"></i>
        </button>
        <h5>${param.pageTitle != null ? param.pageTitle : 'Dashboard'}</h5>
    </div>

    <div class="navbar-right">
        <div class="dropdown">
            <div class="user-dropdown" data-bs-toggle="dropdown" aria-expanded="false">
                <div class="user-avatar">
                    <c:choose>
                        <c:when test="${not empty sessionScope.fullName}">${fn:toUpperCase(fn:substring(sessionScope.fullName, 0, 1))}</c:when>
                        <c:otherwise>U</c:otherwise>
                    </c:choose>
                </div>
                <div class="user-info">
                    <div class="name">${sessionScope.fullName}</div>
                    <div class="role">
                        <c:choose>
                            <c:when test="${sessionScope.role == 'ADMIN'}">Quản trị viên</c:when>
                            <c:otherwise>Nhân viên</c:otherwise>
                        </c:choose>
                    </div>
                </div>
                <i class="bi bi-chevron-down" style="font-size: 12px; color: #94a3b8;"></i>
            </div>
            <ul class="dropdown-menu dropdown-menu-end">
                <li>
                    <a class="dropdown-item" href="${pageContext.request.contextPath}/logout">
                        <i class="bi bi-box-arrow-left me-2"></i>Đăng xuất
                    </a>
                </li>
            </ul>
        </div>
    </div>
</header>

<!-- Hiển thị thông báo thành công / lỗi -->
<c:if test="${not empty sessionScope.message}">
    <div class="alert alert-success alert-dismissible fade show mx-4 mt-3" role="alert">
        <i class="bi bi-check-circle-fill"></i>
        ${sessionScope.message}
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
    <c:remove var="message" scope="session"/>
</c:if>

<c:if test="${not empty sessionScope.error}">
    <div class="alert alert-danger alert-dismissible fade show mx-4 mt-3" role="alert">
        <i class="bi bi-exclamation-triangle-fill"></i>
        ${sessionScope.error}
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
    <c:remove var="error" scope="session"/>
</c:if>

<c:if test="${not empty requestScope.error}">
    <div class="alert alert-danger alert-dismissible fade show mx-4 mt-3" role="alert">
        <i class="bi bi-exclamation-triangle-fill"></i>
        ${requestScope.error}
        <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
    </div>
</c:if>
