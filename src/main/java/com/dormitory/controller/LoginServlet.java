package com.dormitory.controller;

import com.dormitory.dao.StudentDAO;
import com.dormitory.dao.UserDAO;
import com.dormitory.model.Student;
import com.dormitory.model.User;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Servlet xử lý đăng nhập
 * GET: hiển thị form login
 * POST: xác thực tài khoản, tạo session
 */
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDAO userDAO;
    private StudentDAO studentDAO;

    @Override
    public void init() throws ServletException {
        userDAO = new UserDAO();
        studentDAO = new StudentDAO();
    }

    /**
     * Hiển thị trang đăng nhập
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Nếu đã đăng nhập rồi, chuyển thẳng đến dashboard
        HttpSession session = request.getSession(false);
        if (session != null) {
            if (session.getAttribute("user") != null) {
                response.sendRedirect(request.getContextPath() + "/dashboard");
                return;
            } else if (session.getAttribute("student") != null) {
                response.sendRedirect(request.getContextPath() + "/portal/dashboard");
                return;
            }
        }

        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
    }

    /**
     * Xử lý đăng nhập
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Validate input
        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty()) {
            request.setAttribute("error", "Vui lòng nhập đầy đủ tên đăng nhập và mật khẩu!");
            request.getRequestDispatcher("/views/login.jsp").forward(request, response);
            return;
        }

        // Kiểm tra đăng nhập với User (Admin/Staff)
        User user = userDAO.login(username.trim(), password.trim());

        if (user != null) {
            // Đăng nhập thành công Admin/Staff
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("username", user.getUsername());
            session.setAttribute("fullName", user.getFullName());
            session.setAttribute("role", user.getRole());
            session.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(request.getContextPath() + "/dashboard");
            return;
        } 
        
        // Kiểm tra đăng nhập với Student
        Student student = studentDAO.login(username.trim(), password.trim());
        if (student != null) {
            // Đăng nhập thành công Student
            HttpSession session = request.getSession();
            session.setAttribute("student", student);
            session.setAttribute("username", student.getStudentId());
            session.setAttribute("fullName", student.getFullName());
            session.setAttribute("role", "SINHVIEN");
            session.setMaxInactiveInterval(30 * 60);

            response.sendRedirect(request.getContextPath() + "/portal/dashboard");
            return;
        }

        // Đăng nhập thất bại
        request.setAttribute("error", "Tên đăng nhập hoặc mật khẩu không đúng!");
        request.setAttribute("username", username);
        request.getRequestDispatcher("/views/login.jsp").forward(request, response);
    }
}
