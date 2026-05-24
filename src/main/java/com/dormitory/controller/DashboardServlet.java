package com.dormitory.controller;

import com.dormitory.dao.InvoiceDAO;
import com.dormitory.dao.RoomDAO;
import com.dormitory.dao.StudentDAO;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.Map;

/**
 * Servlet xử lý trang Dashboard
 * Tổng hợp thống kê và dữ liệu cho biểu đồ
 */
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;
    private RoomDAO roomDAO;
    private InvoiceDAO invoiceDAO;

    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
        roomDAO = new RoomDAO();
        invoiceDAO = new InvoiceDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Thống kê tổng quan
        int totalStudents = studentDAO.getTotalCount();
        int totalRooms = roomDAO.getTotalCount();
        int availableRooms = roomDAO.getAvailableCount();
        int fullRooms = roomDAO.getFullCount();
        int unpaidInvoices = invoiceDAO.getUnpaidCount();
        BigDecimal totalRevenue = invoiceDAO.getTotalRevenue();

        // Dữ liệu biểu đồ doanh thu theo tháng
        Map<String, BigDecimal> revenueByMonth = invoiceDAO.getRevenueByMonth();

        // Chuyển map thành chuỗi JSON đơn giản cho Chart.js
        StringBuilder monthLabels = new StringBuilder("[");
        StringBuilder monthData = new StringBuilder("[");
        
        if (revenueByMonth.isEmpty()) {
            monthLabels.append("\"Chưa có dữ liệu\"");
            monthData.append("0");
        } else {
            boolean first = true;
            for (Map.Entry<String, BigDecimal> entry : revenueByMonth.entrySet()) {
                if (!first) {
                    monthLabels.append(",");
                    monthData.append(",");
                }
                monthLabels.append("\"").append(entry.getKey()).append("\"");
                monthData.append(entry.getValue());
                first = false;
            }
        }
        
        monthLabels.append("]");
        monthData.append("]");

        // Set attributes cho JSP
        request.setAttribute("totalStudents", totalStudents);
        request.setAttribute("totalRooms", totalRooms);
        request.setAttribute("availableRooms", availableRooms);
        request.setAttribute("fullRooms", fullRooms);
        request.setAttribute("unpaidInvoices", unpaidInvoices);
        request.setAttribute("totalRevenue", totalRevenue);
        request.setAttribute("monthLabels", monthLabels.toString());
        request.setAttribute("monthData", monthData.toString());

        request.getRequestDispatcher("/views/dashboard.jsp").forward(request, response);
    }
}
