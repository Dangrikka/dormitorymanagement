<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>500 - Lỗi hệ thống</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css?v=2" rel="stylesheet">
</head>
<body>
    <div class="login-page">
        <div class="login-card text-center">
            <i class="bi bi-exclamation-triangle" style="font-size: 64px; color: var(--danger);"></i>
            <h2 class="mt-3 mb-2" style="font-weight: 800;">500</h2>
            <p class="text-muted mb-4">Đã xảy ra lỗi hệ thống. Vui lòng thử lại sau.</p>
            <a href="${pageContext.request.contextPath}/dashboard" class="btn btn-primary">
                <i class="bi bi-house-door me-2"></i>Về Dashboard
            </a>
        </div>
    </div>
</body>
</html>
