<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Yêu cầu sửa chữa - KTX Manager</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <%@ include file="/includes/sidebar.jsp" %>

    <div class="main-content">
        <jsp:include page="/includes/navbar.jsp">
            <jsp:param name="pageTitle" value="Yêu cầu sửa chữa" />
        </jsp:include>

        <div class="content-wrapper">
            <c:if test="${not empty message}">
                <div class="alert alert-success alert-dismissible fade show" role="alert">
                    <i class="bi bi-check-circle-fill me-2"></i>${message}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </c:if>
            <c:if test="${not empty error}">
                <div class="alert alert-danger alert-dismissible fade show" role="alert">
                    <i class="bi bi-exclamation-triangle-fill me-2"></i>${error}
                    <button type="button" class="btn-close" data-bs-dismiss="alert" aria-label="Close"></button>
                </div>
            </c:if>

            <div class="row">
                <div class="col-md-4 mb-4 fade-in-up">
                    <div class="card border-0 shadow-sm">
                        <div class="card-header bg-white border-0 pt-4 pb-0">
                            <h5 class="mb-0">Gửi yêu cầu mới</h5>
                        </div>
                        <div class="card-body p-4">
                            <form action="${pageContext.request.contextPath}/portal/maintenance" method="POST">
                                <div class="mb-3">
                                    <label class="form-label">Phân loại sự cố <span class="text-danger">*</span></label>
                                    <select class="form-select" name="title" required>
                                        <option value="Báo hỏng Quạt">Báo hỏng Quạt</option>
                                        <option value="Báo hỏng Đèn">Báo hỏng Đèn</option>
                                        <option value="Báo hỏng Máy lạnh">Báo hỏng Máy lạnh</option>
                                        <option value="Báo hỏng Ống nước">Báo hỏng Ống nước</option>
                                        <option value="Khác">Sự cố khác...</option>
                                    </select>
                                </div>
                                <div class="mb-4">
                                    <label class="form-label">Mô tả chi tiết</label>
                                    <textarea class="form-control" name="description" rows="4" placeholder="Ví dụ: Quạt trần số 2 bị kêu to, không mát..."></textarea>
                                </div>
                                <div class="d-grid">
                                    <button type="submit" class="btn btn-primary"><i class="bi bi-send me-2"></i>Gửi yêu cầu</button>
                                </div>
                            </form>
                        </div>
                    </div>
                </div>

                <div class="col-md-8 fade-in-up delay-1">
                    <div class="card border-0 shadow-sm h-100">
                        <div class="card-header bg-white border-0 pt-4 pb-0">
                            <h5 class="mb-0">Lịch sử yêu cầu của bạn</h5>
                        </div>
                        <div class="card-body p-4">
                            <c:choose>
                                <c:when test="${empty requests}">
                                    <div class="text-center py-4 text-muted">
                                        <i class="bi bi-tools mb-2" style="font-size: 3rem;"></i>
                                        <p>Bạn chưa gửi yêu cầu sửa chữa nào.</p>
                                    </div>
                                </c:when>
                                <c:otherwise>
                                    <div class="table-responsive">
                                        <table class="table table-hover">
                                            <thead class="table-light">
                                                <tr>
                                                    <th>Mã YC</th>
                                                    <th>Ngày gửi</th>
                                                    <th>Sự cố</th>
                                                    <th>Mô tả</th>
                                                    <th>Trạng thái</th>
                                                </tr>
                                            </thead>
                                            <tbody>
                                                <c:forEach var="req" items="${requests}">
                                                    <tr>
                                                        <td>#${req.id}</td>
                                                        <td><fmt:formatDate value="${req.createdAt}" pattern="dd/MM/yyyy HH:mm"/></td>
                                                        <td class="fw-bold">${req.title}</td>
                                                        <td class="text-truncate" style="max-width: 200px;" title="${req.description}">${req.description}</td>
                                                        <td>
                                                            <c:choose>
                                                                <c:when test="${req.status == 'PENDING'}">
                                                                    <span class="badge bg-secondary">Đang chờ</span>
                                                                </c:when>
                                                                <c:when test="${req.status == 'PROCESSING'}">
                                                                    <span class="badge bg-warning text-dark">Đang xử lý</span>
                                                                </c:when>
                                                                <c:when test="${req.status == 'DONE'}">
                                                                    <span class="badge bg-success">Đã xong</span>
                                                                </c:when>
                                                                <c:when test="${req.status == 'REJECTED'}">
                                                                    <span class="badge bg-danger">Từ chối</span>
                                                                </c:when>
                                                            </c:choose>
                                                        </td>
                                                    </tr>
                                                </c:forEach>
                                            </tbody>
                                        </table>
                                    </div>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <%@ include file="/includes/footer.jsp" %>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
