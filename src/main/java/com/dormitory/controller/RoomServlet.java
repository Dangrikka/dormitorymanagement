package com.dormitory.controller;

import com.dormitory.dao.RoomDAO;
import com.dormitory.model.Room;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * Servlet xử lý CRUD phòng ký túc xá
 */
public class RoomServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private RoomDAO roomDAO;

    @Override
    public void init() throws ServletException {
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
                deleteRoom(request, response);
                break;
            default:
                listRooms(request, response);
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
                addRoom(request, response);
                break;
            case "edit":
                updateRoom(request, response);
                break;
            default:
                listRooms(request, response);
                break;
        }
    }

    /**
     * Danh sách phòng
     */
    private void listRooms(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Room> rooms = roomDAO.getAll();
        request.setAttribute("rooms", rooms);
        request.getRequestDispatcher("/views/room/list.jsp").forward(request, response);
    }

    /**
     * Form thêm phòng
     */
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("formAction", "add");
        request.getRequestDispatcher("/views/room/form.jsp").forward(request, response);
    }

    /**
     * Form sửa phòng
     */
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String roomId = request.getParameter("id");
        Room room = roomDAO.getById(roomId);

        if (room == null) {
            request.setAttribute("error", "Không tìm thấy phòng!");
            listRooms(request, response);
            return;
        }

        request.setAttribute("room", room);
        request.setAttribute("formAction", "edit");
        request.getRequestDispatcher("/views/room/form.jsp").forward(request, response);
    }

    /**
     * Thêm phòng mới
     */
    private void addRoom(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Room room = new Room();
        room.setRoomId(request.getParameter("roomId"));
        room.setRoomType(request.getParameter("roomType"));
        room.setCapacity(Integer.parseInt(request.getParameter("capacity")));
        room.setCurrentOccupancy(0);
        room.setStatus("CON_CHO");
        room.setPricePerMonth(new BigDecimal(request.getParameter("pricePerMonth")));

        // Kiểm tra mã phòng đã tồn tại
        if (roomDAO.getById(room.getRoomId()) != null) {
            request.setAttribute("error", "Mã phòng đã tồn tại!");
            request.setAttribute("room", room);
            request.setAttribute("formAction", "add");
            request.getRequestDispatcher("/views/room/form.jsp").forward(request, response);
            return;
        }

        boolean success = roomDAO.insert(room);

        if (success) {
            request.getSession().setAttribute("message", "Thêm phòng thành công!");
        } else {
            request.getSession().setAttribute("error", "Thêm phòng thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/rooms");
    }

    /**
     * Cập nhật phòng
     */
    private void updateRoom(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        Room room = new Room();
        room.setRoomId(request.getParameter("roomId"));
        room.setRoomType(request.getParameter("roomType"));
        room.setCapacity(Integer.parseInt(request.getParameter("capacity")));
        room.setPricePerMonth(new BigDecimal(request.getParameter("pricePerMonth")));

        boolean success = roomDAO.update(room);

        if (success) {
            request.getSession().setAttribute("message", "Cập nhật phòng thành công!");
        } else {
            request.getSession().setAttribute("error", "Cập nhật phòng thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/rooms");
    }

    /**
     * Xóa phòng
     */
    private void deleteRoom(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String roomId = request.getParameter("id");

        // Kiểm tra phòng có người ở không
        Room room = roomDAO.getById(roomId);
        if (room != null && room.getCurrentOccupancy() > 0) {
            request.getSession().setAttribute("error", "Không thể xóa phòng đang có sinh viên ở!");
            response.sendRedirect(request.getContextPath() + "/rooms");
            return;
        }

        boolean success = roomDAO.delete(roomId);

        if (success) {
            request.getSession().setAttribute("message", "Xóa phòng thành công!");
        } else {
            request.getSession().setAttribute("error", "Xóa phòng thất bại!");
        }

        response.sendRedirect(request.getContextPath() + "/rooms");
    }
}
