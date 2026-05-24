package com.dormitory.controller;

import com.dormitory.dao.MaintenanceRequestDAO;
import com.dormitory.model.MaintenanceRequest;
import com.dormitory.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class StudentMaintenanceServlet extends HttpServlet {
    private MaintenanceRequestDAO maintenanceDAO;

    @Override
    public void init() throws ServletException {
        maintenanceDAO = new MaintenanceRequestDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        Student student = (Student) session.getAttribute("student");

        List<MaintenanceRequest> requests = maintenanceDAO.getByStudentId(student.getStudentId());
        request.setAttribute("requests", requests);
        
        request.getRequestDispatcher("/views/portal/maintenance.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        HttpSession session = request.getSession(false);
        Student student = (Student) session.getAttribute("student");

        String title = request.getParameter("title");
        String description = request.getParameter("description");

        if (student.getRoomId() == null || student.getRoomId().isEmpty()) {
            request.setAttribute("error", "Bạn hiện chưa được xếp phòng, không thể gửi yêu cầu!");
            doGet(request, response);
            return;
        }

        MaintenanceRequest req = new MaintenanceRequest();
        req.setStudentId(student.getStudentId());
        req.setRoomId(student.getRoomId());
        req.setTitle(title);
        req.setDescription(description);

        if (maintenanceDAO.insert(req)) {
            request.setAttribute("message", "Gửi yêu cầu sửa chữa thành công!");
        } else {
            request.setAttribute("error", "Có lỗi xảy ra, vui lòng thử lại!");
        }

        doGet(request, response);
    }
}
