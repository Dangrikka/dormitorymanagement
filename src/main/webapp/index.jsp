<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    // Nếu đã đăng nhập, chuyển đến dashboard
    if (session.getAttribute("user") != null) {
        response.sendRedirect(request.getContextPath() + "/dashboard");
        return;
    }
    // Chưa đăng nhập, chuyển đến login
    response.sendRedirect(request.getContextPath() + "/login");
%>
