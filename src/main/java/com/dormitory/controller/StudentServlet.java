package com.dormitory.controller;

import com.dormitory.dao.RoomDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Room;
import com.dormitory.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

/**
 * Servlet xử lý CRUD sinh viên
 * Sử dụng parameter 'action' để phân biệt thao tác
 */
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private StudentDAO studentDAO;
    private RoomDAO roomDAO;

    @Override
    public void init() throws ServletException {
        studentDAO = new StudentDAO();
        roomDAO = new RoomDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteStudent(request, response);
                break;
            case "search":
                searchStudents(request, response);
                break;
            default:
                listStudents(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                addStudent(request, response);
                break;
            case "edit":
                updateStudent(request, response);
                break;
            default:
                listStudents(request, response);
                break;
        }
    }

    /**
     * Hiển thị danh sách sinh viên (có phân trang)
     */
    private void listStudents(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Phân trang
        int page = 1;
        int pageSize = 10;

        String pageStr = request.getParameter("page");
        if (pageStr != null && !pageStr.isEmpty()) {
            try {
                page = Integer.parseInt(pageStr);
            } catch (NumberFormatException e) {
                page = 1;
            }
        }

        List<Student> students = studentDAO.getByPage(page, pageSize);
        int totalStudents = studentDAO.getTotalCount();
        int totalPages = (int) Math.ceil((double) totalStudents / pageSize);

        request.setAttribute("students", students);
        request.setAttribute("currentPage", page);
        request.setAttribute("totalPages", totalPages);
        request.setAttribute("totalStudents", totalStudents);

        request.getRequestDispatcher("/views/student/list.jsp").forward(request, response);
    }

    /**
     * Hiển thị form thêm sinh viên
     */
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Room> rooms = roomDAO.getAvailableRooms();
        request.setAttribute("rooms", rooms);
        request.setAttribute("formAction", "add");
        request.getRequestDispatcher("/views/student/form.jsp").forward(request, response);
    }

    /**
     * Hiển thị form sửa sinh viên
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentId = request.getParameter("id");
        Student student = studentDAO.getById(studentId);

        if (student == null) {
            request.setAttribute("error", "Không tìm thấy sinh viên!");
            listStudents(request, response);
            return;
        }

        List<Room> rooms = roomDAO.getAll();
        request.setAttribute("student", student);
        request.setAttribute("rooms", rooms);
        request.setAttribute("formAction", "edit");
        request.getRequestDispatcher("/views/student/form.jsp").forward(request, response);
    }

    /**
     * Thêm sinh viên mới
     */
    private void addStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Student student = new Student();
        student.setStudentId(request.getParameter("studentId"));
        student.setFullName(request.getParameter("fullName"));
        student.setGender(request.getParameter("gender"));
        student.setBirthDate(Date.valueOf(request.getParameter("birthDate")));
        student.setPhone(request.getParameter("phone"));
        student.setEmail(request.getParameter("email"));

        String roomId = request.getParameter("roomId");
        if (roomId != null && !roomId.isEmpty()) {
            student.setRoomId(roomId);
        }

        // Kiểm tra MSSV đã tồn tại chưa
        if (studentDAO.getById(student.getStudentId()) != null) {
            request.setAttribute("error", "MSSV đã tồn tại!");
            request.setAttribute("student", student);
            List<Room> rooms = roomDAO.getAvailableRooms();
            request.setAttribute("rooms", rooms);
            request.setAttribute("formAction", "add");
            request.getRequestDispatcher("/views/student/form.jsp").forward(request, response);
            return;
        }

        boolean success = studentDAO.insert(student);

        if (success) {
            // Cập nhật số người trong phòng nếu có chọn phòng
            if (roomId != null && !roomId.isEmpty()) {
                roomDAO.incrementOccupancy(roomId);
            }
            request.getSession().setAttribute("message", "Thêm sinh viên thành công!");
        } else {
            request.getSession().setAttribute("error", "Thêm sinh viên thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }

    /**
     * Cập nhật sinh viên
     */
    private void updateStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentId = request.getParameter("studentId");
        Student oldStudent = studentDAO.getById(studentId);

        Student student = new Student();
        student.setStudentId(studentId);
        student.setFullName(request.getParameter("fullName"));
        student.setGender(request.getParameter("gender"));
        student.setBirthDate(Date.valueOf(request.getParameter("birthDate")));
        student.setPhone(request.getParameter("phone"));
        student.setEmail(request.getParameter("email"));

        String newRoomId = request.getParameter("roomId");
        if (newRoomId != null && !newRoomId.isEmpty()) {
            student.setRoomId(newRoomId);
        }

        boolean success = studentDAO.update(student);

        if (success) {
            // Cập nhật occupancy nếu đổi phòng
            String oldRoomId = oldStudent != null ? oldStudent.getRoomId() : null;
            if (oldRoomId != null && !oldRoomId.equals(newRoomId)) {
                roomDAO.decrementOccupancy(oldRoomId);
                if (newRoomId != null && !newRoomId.isEmpty()) {
                    roomDAO.incrementOccupancy(newRoomId);
                }
            } else if (oldRoomId == null && newRoomId != null && !newRoomId.isEmpty()) {
                roomDAO.incrementOccupancy(newRoomId);
            }

            request.getSession().setAttribute("message", "Cập nhật sinh viên thành công!");
        } else {
            request.getSession().setAttribute("error", "Cập nhật sinh viên thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }

    /**
     * Xóa sinh viên
     */
    private void deleteStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentId = request.getParameter("id");
        Student student = studentDAO.getById(studentId);

        boolean success = studentDAO.delete(studentId);

        if (success) {
            // Giảm occupancy phòng cũ
            if (student != null && student.getRoomId() != null) {
                roomDAO.decrementOccupancy(student.getRoomId());
            }
            request.getSession().setAttribute("message", "Xóa sinh viên thành công!");
        } else {
            request.getSession().setAttribute("error", "Xóa sinh viên thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/students");
    }

    /**
     * Tìm kiếm sinh viên
     */
    private void searchStudents(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        List<Student> students;

        if (keyword != null && !keyword.trim().isEmpty()) {
            students = studentDAO.search(keyword.trim());
        } else {
            students = studentDAO.getAll();
        }

        request.setAttribute("students", students);
        request.setAttribute("keyword", keyword);
        request.setAttribute("totalStudents", students.size());
        request.setAttribute("currentPage", 1);
        request.setAttribute("totalPages", 1);

        request.getRequestDispatcher("/views/student/list.jsp").forward(request, response);
    }
}
