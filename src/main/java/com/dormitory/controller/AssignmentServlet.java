package com.dormitory.controller;

import com.dormitory.dao.AssignmentDAO;
import com.dormitory.dao.RoomDAO;
import com.dormitory.dao.StudentDAO;
import com.dormitory.model.Room;
import com.dormitory.model.RoomAssignment;
import com.dormitory.model.Student;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

/**
 * Servlet xử lý xếp phòng, chuyển phòng, trả phòng
 */
public class AssignmentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private AssignmentDAO assignmentDAO;
    private StudentDAO studentDAO;
    private RoomDAO roomDAO;

    @Override
    public void init() throws ServletException {
        assignmentDAO = new AssignmentDAO();
        studentDAO = new StudentDAO();
        roomDAO = new RoomDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "assign":
                showAssignForm(request, response);
                break;
            case "transfer":
                showTransferForm(request, response);
                break;
            case "release":
                releaseRoom(request, response);
                break;
            default:
                listAssignments(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "assign":
                assignStudent(request, response);
                break;
            case "transfer":
                transferRoom(request, response);
                break;
            default:
                listAssignments(request, response);
                break;
        }
    }

    /**
     * Danh sách xếp phòng
     */
    private void listAssignments(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<RoomAssignment> assignments = assignmentDAO.getAll();
        request.setAttribute("assignments", assignments);
        request.getRequestDispatcher("/views/assignment/list.jsp").forward(request, response);
    }

    /**
     * Form xếp phòng mới
     */
    private void showAssignForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Student> studentsWithoutRoom = studentDAO.getStudentsWithoutRoom();
        List<Room> availableRooms = roomDAO.getAvailableRooms();

        request.setAttribute("students", studentsWithoutRoom);
        request.setAttribute("rooms", availableRooms);
        request.setAttribute("formAction", "assign");
        request.getRequestDispatcher("/views/assignment/form.jsp").forward(request, response);
    }

    /**
     * Form chuyển phòng
     */
    private void showTransferForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        RoomAssignment assignment = assignmentDAO.getById(id);

        if (assignment == null) {
            request.getSession().setAttribute("error", "Không tìm thấy thông tin xếp phòng!");
            response.sendRedirect(request.getContextPath() + "/assignments");
            return;
        }

        List<Room> availableRooms = roomDAO.getAvailableRooms();

        request.setAttribute("assignment", assignment);
        request.setAttribute("rooms", availableRooms);
        request.setAttribute("formAction", "transfer");
        request.getRequestDispatcher("/views/assignment/form.jsp").forward(request, response);
    }

    /**
     * Xếp sinh viên vào phòng
     */
    private void assignStudent(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String studentId = request.getParameter("studentId");
        String roomId = request.getParameter("roomId");
        Date startDate = Date.valueOf(request.getParameter("startDate"));

        // Kiểm tra phòng còn chỗ
        Room room = roomDAO.getById(roomId);
        if (room == null || !room.isAvailable()) {
            request.getSession().setAttribute("error", "Phòng đã đầy hoặc không tồn tại!");
            response.sendRedirect(request.getContextPath() + "/assignments?action=assign");
            return;
        }

        // Kiểm tra sinh viên đã có phòng chưa
        RoomAssignment existing = assignmentDAO.getActiveByStudent(studentId);
        if (existing != null) {
            request.getSession().setAttribute("error", "Sinh viên đã được xếp phòng!");
            response.sendRedirect(request.getContextPath() + "/assignments?action=assign");
            return;
        }

        // Tạo assignment mới
        RoomAssignment assignment = new RoomAssignment();
        assignment.setStudentId(studentId);
        assignment.setRoomId(roomId);
        assignment.setStartDate(startDate);

        boolean success = assignmentDAO.assignStudent(assignment);

        if (success) {
            // Cập nhật phòng cho sinh viên
            studentDAO.updateRoom(studentId, roomId);
            // Tăng số người trong phòng
            roomDAO.incrementOccupancy(roomId);
            request.getSession().setAttribute("message", "Xếp phòng thành công!");
        } else {
            request.getSession().setAttribute("error", "Xếp phòng thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/assignments");
    }

    /**
     * Chuyển phòng cho sinh viên
     */
    private void transferRoom(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int assignmentId = Integer.parseInt(request.getParameter("assignmentId"));
        String newRoomId = request.getParameter("roomId");
        Date today = new Date(System.currentTimeMillis());

        RoomAssignment oldAssignment = assignmentDAO.getById(assignmentId);
        if (oldAssignment == null) {
            request.getSession().setAttribute("error", "Không tìm thấy thông tin xếp phòng!");
            response.sendRedirect(request.getContextPath() + "/assignments");
            return;
        }

        // Kiểm tra phòng mới còn chỗ
        Room newRoom = roomDAO.getById(newRoomId);
        if (newRoom == null || !newRoom.isAvailable()) {
            request.getSession().setAttribute("error", "Phòng mới đã đầy!");
            response.sendRedirect(request.getContextPath() + "/assignments");
            return;
        }

        String studentId = oldAssignment.getStudentId();
        String oldRoomId = oldAssignment.getRoomId();

        // 1. Deactivate assignment cũ
        assignmentDAO.releaseRoom(assignmentId, today);

        // 2. Tạo assignment mới
        RoomAssignment newAssignment = new RoomAssignment();
        newAssignment.setStudentId(studentId);
        newAssignment.setRoomId(newRoomId);
        newAssignment.setStartDate(today);
        assignmentDAO.assignStudent(newAssignment);

        // 3. Cập nhật phòng cho sinh viên
        studentDAO.updateRoom(studentId, newRoomId);

        // 4. Cập nhật occupancy
        roomDAO.decrementOccupancy(oldRoomId);
        roomDAO.incrementOccupancy(newRoomId);

        request.getSession().setAttribute("message", "Chuyển phòng thành công!");
        response.sendRedirect(request.getContextPath() + "/assignments");
    }

    /**
     * Trả phòng
     */
    private void releaseRoom(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        Date today = new Date(System.currentTimeMillis());

        RoomAssignment assignment = assignmentDAO.getById(id);
        if (assignment == null) {
            request.getSession().setAttribute("error", "Không tìm thấy thông tin xếp phòng!");
            response.sendRedirect(request.getContextPath() + "/assignments");
            return;
        }

        // Deactivate assignment
        boolean success = assignmentDAO.releaseRoom(id, today);

        if (success) {
            // Xóa phòng của sinh viên
            studentDAO.updateRoom(assignment.getStudentId(), null);
            // Giảm occupancy
            roomDAO.decrementOccupancy(assignment.getRoomId());
            request.getSession().setAttribute("message", "Trả phòng thành công!");
        } else {
            request.getSession().setAttribute("error", "Trả phòng thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/assignments");
    }
}
