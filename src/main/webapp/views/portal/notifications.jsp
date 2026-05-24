<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thông báo KTX - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Bảng thông báo" />
        </jsp:include>

        <div class="content-wrapper">
            <c:choose>
                <c:when test="${empty notifications}">
                    <div class="card border-0 shadow-sm text-center py-5 fade-in-up">
                        <div class="card-body">
                            <i class="bi bi-bell-slash text-muted" style="font-size: 4rem;"></i>
                            <h4 class="mt-3">Chưa có thông báo nào</h4>
                            <p class="text-muted">Bạn đã xem hết các thông báo từ Ban quản lý.</p>
                        </div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="row fade-in-up">
                        <div class="col-12">
                            <c:forEach var="notif" items="${notifications}" varStatus="status">
                                <div class="card border-0 shadow-sm mb-3">
                                    <div class="card-body p-4 d-flex">
                                        <div class="me-4 d-none d-md-block">
                                            <div class="rounded-circle d-flex align-items-center justify-content-center text-white
                                                <c:choose>
                                                    <c:when test="${notif.type == 'FEE'}">bg-danger</c:when>
                                                    <c:when test="${notif.type == 'RULE'}">bg-warning text-dark</c:when>
                                                    <c:otherwise>bg-primary</c:otherwise>
                                                </c:choose>
                                            " style="width: 50px; height: 50px; font-size: 24px;">
                                                <c:choose>
                                                    <c:when test="${notif.type == 'FEE'}"><i class="bi bi-cash"></i></c:when>
                                                    <c:when test="${notif.type == 'RULE'}"><i class="bi bi-exclamation-triangle"></i></c:when>
                                                    <c:otherwise><i class="bi bi-info-circle"></i></c:otherwise>
                                                </c:choose>
                                            </div>
                                        </div>
                                        <div class="flex-grow-1">
                                            <div class="d-flex justify-content-between align-items-center mb-2">
                                                <h5 class="mb-0 text-primary fw-bold">${notif.title}</h5>
                                                <small class="text-muted"><i class="bi bi-clock me-1"></i><fmt:formatDate value="${notif.createdAt}" pattern="dd/MM/yyyy HH:mm"/></small>
                                            </div>
                                            <div class="mb-2">
                                                <c:choose>
                                                    <c:when test="${notif.type == 'FEE'}"><span class="badge bg-danger-subtle text-danger border border-danger-subtle">Học phí / Phí KTX</span></c:when>
                                                    <c:when test="${notif.type == 'RULE'}"><span class="badge bg-warning-subtle text-warning-emphasis border border-warning-subtle">Nội quy</span></c:when>
                                                    <c:otherwise><span class="badge bg-primary-subtle text-primary border border-primary-subtle">Chung</span></c:otherwise>
                                                </c:choose>
                                            </div>
                                            <p class="mb-0 text-dark" style="white-space: pre-line;">${notif.content}</p>
                                        </div>
                                    </div>
                                </div>
                            </c:forEach>
                        </div>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <%@ include file="/includes/footer.jsp" %>
</body>
</html>
