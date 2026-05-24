<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Xếp phòng - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Quản lý Xếp phòng" />
        </jsp:include>

        <div class="content-wrapper">
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-arrow-left-right me-2" style="color: var(--info);"></i>
                    Quản lý Xếp phòng
                </h1>
                <a href="${pageContext.request.contextPath}/assignments?action=assign" class="btn btn-primary">
                    <i class="bi bi-plus-lg"></i> Xếp phòng mới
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
                                    <th>Họ tên</th>
                                    <th>Phòng</th>
                                    <th>Loại phòng</th>
                                    <th>Ngày bắt đầu</th>
                                    <th>Ngày kết thúc</th>
                                    <th>Trạng thái</th>
                                    <th class="text-center">Thao tác</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty assignments}">
                                        <c:forEach var="a" items="${assignments}" varStatus="loop">
                                            <tr>
                                                <td>${loop.index + 1}</td>
                                                <td><strong>${a.studentId}</strong></td>
                                                <td>${a.studentName}</td>
                                                <td><span class="badge-status active-badge">${a.roomId}</span></td>
                                                <td>${a.roomType}</td>
                                                <td><fmt:formatDate value="${a.startDate}" pattern="dd/MM/yyyy"/></td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${not empty a.endDate}">
                                                            <fmt:formatDate value="${a.endDate}" pattern="dd/MM/yyyy"/>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="text-muted">-</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${a.status == 'ACTIVE'}">
                                                            <span class="badge-status available">Đang ở</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="badge-status inactive-badge">Đã trả</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td class="text-center">
                                                    <c:if test="${a.status == 'ACTIVE'}">
                                                        <a href="${pageContext.request.contextPath}/assignments?action=transfer&id=${a.id}"
                                                           class="btn btn-action btn-info" title="Chuyển phòng">
                                                            <i class="bi bi-arrow-left-right"></i>
                                                        </a>
                                                        <a href="${pageContext.request.contextPath}/assignments?action=release&id=${a.id}"
                                                           class="btn btn-action btn-danger btn-delete"
                                                           data-name="xếp phòng của ${a.studentName}" title="Trả phòng">
                                                            <i class="bi bi-box-arrow-right"></i>
                                                        </a>
                                                    </c:if>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr>
                                            <td colspan="9">
                                                <div class="empty-state">
                                                    <i class="bi bi-arrow-left-right"></i>
                                                    <p>Chưa có dữ liệu xếp phòng</p>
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
