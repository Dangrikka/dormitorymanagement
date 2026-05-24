<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Thông tin phòng - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Thông tin phòng ở" />
        </jsp:include>

        <div class="content-wrapper">
            <c:choose>
                <c:when test="${empty room}">
                    <div class="card border-0 shadow-sm text-center py-5 fade-in-up">
                        <div class="card-body">
                            <i class="bi bi-house-x text-muted" style="font-size: 4rem;"></i>
                            <h4 class="mt-3">Bạn chưa được xếp phòng</h4>
                            <p class="text-muted">Vui lòng liên hệ Ban quản lý KTX để được sắp xếp phòng ở.</p>
                        </div>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="row fade-in-up">
                        <div class="col-md-4 mb-4">
                            <div class="card border-0 shadow-sm h-100">
                                <div class="card-header bg-white border-0 pt-4 pb-0">
                                    <h5 class="mb-0"><i class="bi bi-info-circle-fill text-primary me-2"></i>Chi tiết phòng</h5>
                                </div>
                                <div class="card-body p-4">
                                    <div class="d-flex justify-content-between mb-3 border-bottom pb-2">
                                        <span class="text-muted">Mã phòng:</span>
                                        <span class="fw-bold fs-5">${room.roomId}</span>
                                    </div>
                                    <div class="d-flex justify-content-between mb-3 border-bottom pb-2">
                                        <span class="text-muted">Loại phòng:</span>
                                        <span class="fw-bold">${room.roomType}</span>
                                    </div>
                                    <div class="d-flex justify-content-between mb-3 border-bottom pb-2">
                                        <span class="text-muted">Giá thuê:</span>
                                        <span class="fw-bold text-success"><fmt:formatNumber value="${room.pricePerMonth}" pattern="#,###"/> VNĐ/tháng</span>
                                    </div>
                                    <div class="d-flex justify-content-between mb-3 border-bottom pb-2">
                                        <span class="text-muted">Sức chứa:</span>
                                        <span class="fw-bold">${room.capacity} người</span>
                                    </div>
                                    <div class="d-flex justify-content-between mb-3">
                                        <span class="text-muted">Đang ở:</span>
                                        <span class="fw-bold text-primary">${room.currentOccupancy} người</span>
                                    </div>
                                    <div class="progress mt-2" style="height: 10px;">
                                        <div class="progress-bar ${room.currentOccupancy == room.capacity ? 'bg-danger' : 'bg-success'}" 
                                             role="progressbar" 
                                             style="width: ${(room.currentOccupancy / room.capacity) * 100}%"></div>
                                    </div>
                                </div>
                            </div>
                        </div>

                        <div class="col-md-8 mb-4">
                            <div class="card border-0 shadow-sm h-100">
                                <div class="card-header bg-white border-0 pt-4 pb-0">
                                    <h5 class="mb-0"><i class="bi bi-people-fill text-primary me-2"></i>Danh sách bạn cùng phòng</h5>
                                </div>
                                <div class="card-body p-4">
                                    <div class="table-responsive">
                                        <table class="table table-hover align-middle">
                                            <thead class="table-light">
                                                <tr>
                                                    <th>STT</th>
                                                    <th>Họ và tên</th>
                                                    <th>Năm sinh</th>
                                                    <th>Số điện thoại</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <c:forEach var="rm" items="${roommates}" varStatus="status">
                                                    <tr class="${rm.studentId == sessionScope.student.studentId ? 'table-primary' : ''}">
                                                        <td>${status.index + 1}</td>
                                                        <td>
                                                            <div class="d-flex align-items-center">
                                                                <div class="rounded-circle bg-secondary text-white d-flex align-items-center justify-content-center me-2" style="width: 32px; height: 32px; font-size: 14px;">
                                                                    ${fn:toUpperCase(fn:substring(rm.fullName, 0, 1))}
                                                                </div>
                                                                <div>
                                                                    <div class="fw-bold">${rm.fullName} ${rm.studentId == sessionScope.student.studentId ? '(Bạn)' : ''}</div>
                                                                    <div class="small text-muted">${rm.studentId}</div>
                                                                </div>
                                                            </div>
                                                        </td>
                                                        <td><fmt:formatDate value="${rm.birthDate}" pattern="yyyy"/></td>
                                                        <td>${rm.phone}</td>
                                                    </tr>
                                                </c:forEach>
                                            </tbody>
                                        </table>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>
    </div>

    <%@ include file="/includes/footer.jsp" %>
</body>
</html>
