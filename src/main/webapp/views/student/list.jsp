<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Quản lý Sinh viên - KTX Manager</title>
    <meta name="description" content="Danh sách sinh viên ký túc xá">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Quản lý Sinh viên" />
        </jsp:include>

        <div class="content-wrapper">
            <!-- Page Header -->
            <div class="page-header">
                <h1 class="page-title">
                    <i class="bi bi-people-fill me-2" style="color: var(--primary);"></i>
                    Danh sách Sinh viên
                    <span class="badge bg-primary ms-2" style="font-size: 14px;">${totalStudents}</span>
                </h1>
                <div class="d-flex gap-2">
                    <!-- Search -->
                    <div class="search-box">
                        <i class="bi bi-search"></i>
                        <input type="text" class="form-control" id="searchInput"
                               placeholder="Tìm kiếm sinh viên..."
                               value="${keyword}" style="width: 250px;">
                    </div>
                    <!-- Add Button -->
                    <a href="${pageContext.request.contextPath}/students?action=add" class="btn btn-primary">
                        <i class="bi bi-plus-lg"></i> Thêm SV
                    </a>
                </div>
            </div>

            <!-- Student Table -->
            <div class="card fade-in-up">
                <div class="card-body p-0">
                    <div class="table-wrapper">
                        <table class="table table-hover" id="studentTable">
                            <thead>
                                <tr>
                                    <th>#</th>
                                    <th>MSSV</th>
                                    <th>Họ tên</th>
                                    <th>Giới tính</th>
                                    <th>Ngày sinh</th>
                                    <th>SĐT</th>
                                    <th>Email</th>
                                    <th>Phòng</th>
                                    <th class="text-center">Thao tác</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:choose>
                                    <c:when test="${not empty students}">
                                        <c:forEach var="student" items="${students}" varStatus="loop">
                                            <tr>
                                                <td>${loop.index + 1 + (currentPage - 1) * 10}</td>
                                                <td><strong>${student.studentId}</strong></td>
                                                <td>${student.fullName}</td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${student.gender == 'Nam'}">
                                                            <span class="text-primary"><i class="bi bi-gender-male"></i> Nam</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="text-danger"><i class="bi bi-gender-female"></i> Nữ</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td><fmt:formatDate value="${student.birthDate}" pattern="dd/MM/yyyy"/></td>
                                                <td>${student.phone}</td>
                                                <td>${student.email}</td>
                                                <td>
                                                    <c:choose>
                                                        <c:when test="${not empty student.roomId}">
                                                            <span class="badge-status active-badge">${student.roomId}</span>
                                                        </c:when>
                                                        <c:otherwise>
                                                            <span class="text-muted">Chưa xếp</span>
                                                        </c:otherwise>
                                                    </c:choose>
                                                </td>
                                                <td class="text-center">
                                                    <a href="${pageContext.request.contextPath}/students?action=edit&id=${student.studentId}"
                                                       class="btn btn-action btn-warning" title="Sửa">
                                                        <i class="bi bi-pencil-fill"></i>
                                                    </a>
                                                    <a href="${pageContext.request.contextPath}/students?action=delete&id=${student.studentId}"
                                                       class="btn btn-action btn-danger btn-delete"
                                                       data-name="${student.fullName}" title="Xóa">
                                                        <i class="bi bi-trash-fill"></i>
                                                    </a>
                                                </td>
                                            </tr>
                                        </c:forEach>
                                    </c:when>
                                    <c:otherwise>
                                        <tr>
                                            <td colspan="9">
                                                <div class="empty-state">
                                                    <i class="bi bi-people"></i>
                                                    <p>Chưa có sinh viên nào</p>
                                                </div>
                                            </td>
                                        </tr>
                                    </c:otherwise>
                                </c:choose>
                            </tbody>
                        </table>
                    </div>
                </div>

                <!-- Pagination -->
                <c:if test="${totalPages > 1}">
                    <div class="card-body pt-0">
                        <nav aria-label="Student pagination">
                            <ul class="pagination justify-content-center mb-0">
                                <li class="page-item ${currentPage == 1 ? 'disabled' : ''}">
                                    <a class="page-link" href="${pageContext.request.contextPath}/students?page=${currentPage - 1}">
                                        <i class="bi bi-chevron-left"></i>
                                    </a>
                                </li>
                                <c:forEach begin="1" end="${totalPages}" var="i">
                                    <li class="page-item ${currentPage == i ? 'active' : ''}">
                                        <a class="page-link" href="${pageContext.request.contextPath}/students?page=${i}">${i}</a>
                                    </li>
                                </c:forEach>
                                <li class="page-item ${currentPage == totalPages ? 'disabled' : ''}">
                                    <a class="page-link" href="${pageContext.request.contextPath}/students?page=${currentPage + 1}">
                                        <i class="bi bi-chevron-right"></i>
                                    </a>
                                </li>
                            </ul>
                        </nav>
                    </div>
                </c:if>
            </div>
        </div>

        <%@ include file="/includes/footer.jsp" %>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>
