package com.dormitory.controller;

import com.dormitory.dao.InvoiceDAO;
import com.dormitory.dao.RoomDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.dao.UserDAO;
import com.dormitory.model.Invoice;
import com.dormitory.model.Room;
import com.dormitory.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

public class StudentPortalServlet extends HttpServlet {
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
        String path = request.getServletPath();
        HttpSession session = request.getSession(false);
        Student student = (Student) session.getAttribute("student");

        switch (path) {
            case "/portal/dashboard":
                showDashboard(request, response, student);
                break;
            case "/portal/profile":
                showProfile(request, response, student);
                break;
            case "/portal/room":
                showRoom(request, response, student);
                break;
            case "/portal/invoices":
                showInvoices(request, response, student);
                break;
            default:
                response.sendRedirect(request.getContextPath() + "/portal/dashboard");
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        HttpSession session = request.getSession(false);
        Student student = (Student) session.getAttribute("student");

        if ("/portal/profile".equals(path)) {
            String action = request.getParameter("action");
            if ("updateContact".equals(action)) {
                String phone = request.getParameter("phone");
                String email = request.getParameter("email");
                
                if (studentDAO.updateContact(student.getStudentId(), phone, email)) {
                    // Cập nhật lại session
                    student.setPhone(phone);
                    student.setEmail(email);
                    session.setAttribute("student", student);
                    request.setAttribute("message", "Cập nhật thông tin liên hệ thành công!");
                } else {
                    request.setAttribute("error", "Có lỗi xảy ra khi cập nhật!");
                }
            } else if ("updatePassword".equals(action)) {
                String oldPass = request.getParameter("oldPassword");
                String newPass = request.getParameter("newPassword");
                String confirmPass = request.getParameter("confirmPassword");
                
                if (!newPass.equals(confirmPass)) {
                    request.setAttribute("error", "Mật khẩu mới không khớp!");
                } else if (!UserDAO.md5Hash(oldPass).equals(student.getPassword())) {
                    request.setAttribute("error", "Mật khẩu cũ không đúng!");
                } else {
                    if (studentDAO.updatePassword(student.getStudentId(), newPass)) {
                        student.setPassword(UserDAO.md5Hash(newPass));
                        session.setAttribute("student", student);
                        request.setAttribute("message", "Đổi mật khẩu thành công!");
                    } else {
                        request.setAttribute("error", "Có lỗi xảy ra khi đổi mật khẩu!");
                    }
                }
            }
            showProfile(request, response, student);
        }
    }

    private void showDashboard(HttpServletRequest request, HttpServletResponse response, Student student)
            throws ServletException, IOException {
        // Có thể load thống kê nhanh cho sinh viên nếu cần
        request.getRequestDispatcher("/views/portal/dashboard.jsp").forward(request, response);
    }

    private void showProfile(HttpServletRequest request, HttpServletResponse response, Student student)
            throws ServletException, IOException {
        request.getRequestDispatcher("/views/portal/profile.jsp").forward(request, response);
    }

    private void showRoom(HttpServletRequest request, HttpServletResponse response, Student student)
            throws ServletException, IOException {
        if (student.getRoomId() != null) {
            Room room = roomDAO.getById(student.getRoomId());
            List<Student> roommates = studentDAO.getByRoomId(student.getRoomId());
            request.setAttribute("room", room);
            request.setAttribute("roommates", roommates);
        }
        request.getRequestDispatcher("/views/portal/room.jsp").forward(request, response);
    }

    private void showInvoices(HttpServletRequest request, HttpServletResponse response, Student student)
            throws ServletException, IOException {
        List<Invoice> invoices = invoiceDAO.getByStudentId(student.getStudentId());
        request.setAttribute("invoices", invoices);
        request.getRequestDispatcher("/views/portal/invoices.jsp").forward(request, response);
    }
}
