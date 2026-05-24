package com.dormitory.dao;

import com.dormitory.model.Room;
import com.dormitory.utils.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class xử lý thao tác database cho Room
 * Hỗ trợ CRUD đầy đủ và quản lý trạng thái phòng
 */
public class RoomDAO {

    /**
     * Lấy tất cả phòng
     * @return danh sách phòng
     */
    public List<Room> getAll() {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms ORDER BY room_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToRoom(rs));
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.getAll: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy phòng theo mã phòng
     * @param roomId mã phòng
     * @return Room object hoặc null
     */
    public Room getById(String roomId) {
        String sql = "SELECT * FROM rooms WHERE room_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToRoom(rs);
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.getById: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Thêm phòng mới
     * @param room đối tượng phòng
     * @return true nếu thành công
     */
    public boolean insert(Room room) {
        String sql = "INSERT INTO rooms (room_id, room_type, capacity, current_occupancy, status, price_per_month) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, room.getRoomId());
            ps.setString(2, room.getRoomType());
            ps.setInt(3, room.getCapacity());
            ps.setInt(4, room.getCurrentOccupancy());
            ps.setString(5, room.getStatus());
            ps.setBigDecimal(6, room.getPricePerMonth());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.insert: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật thông tin phòng
     * @param room đối tượng phòng
     * @return true nếu thành công
     */
    public boolean update(Room room) {
        String sql = "UPDATE rooms SET room_type = ?, capacity = ?, price_per_month = ? WHERE room_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, room.getRoomType());
            ps.setInt(2, room.getCapacity());
            ps.setBigDecimal(3, room.getPricePerMonth());
            ps.setString(4, room.getRoomId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.update: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Xóa phòng theo mã phòng
     * @param roomId mã phòng
     * @return true nếu thành công
     */
    public boolean delete(String roomId) {
        String sql = "DELETE FROM rooms WHERE room_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.delete: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Lấy danh sách phòng còn chỗ trống
     * @return danh sách phòng available
     */
    public List<Room> getAvailableRooms() {
        List<Room> list = new ArrayList<>();
        String sql = "SELECT * FROM rooms WHERE current_occupancy < capacity ORDER BY room_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToRoom(rs));
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.getAvailableRooms: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Tăng số người hiện tại trong phòng lên 1
     * Cập nhật trạng thái phòng nếu đầy
     * @param roomId mã phòng
     * @return true nếu thành công
     */
    public boolean incrementOccupancy(String roomId) {
        String sql = "UPDATE rooms SET current_occupancy = current_occupancy + 1, " +
                     "status = CASE WHEN current_occupancy + 1 >= capacity THEN 'DAY' ELSE 'CON_CHO' END " +
                     "WHERE room_id = ? AND current_occupancy < capacity";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.incrementOccupancy: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Giảm số người hiện tại trong phòng đi 1
     * Cập nhật trạng thái phòng nếu có chỗ trống
     * @param roomId mã phòng
     * @return true nếu thành công
     */
    public boolean decrementOccupancy(String roomId) {
        String sql = "UPDATE rooms SET current_occupancy = current_occupancy - 1, " +
                     "status = 'CON_CHO' " +
                     "WHERE room_id = ? AND current_occupancy > 0";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roomId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.decrementOccupancy: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đếm tổng số phòng
     * @return tổng số phòng
     */
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) FROM rooms";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.getTotalCount: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Đếm phòng còn chỗ trống
     * @return số phòng available
     */
    public int getAvailableCount() {
        String sql = "SELECT COUNT(*) FROM rooms WHERE current_occupancy < capacity";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.getAvailableCount: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Đếm phòng đầy
     * @return số phòng đầy
     */
    public int getFullCount() {
        String sql = "SELECT COUNT(*) FROM rooms WHERE current_occupancy >= capacity";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println(">> ERROR RoomDAO.getFullCount: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Map ResultSet thành Room object
     */
    private Room mapResultSetToRoom(ResultSet rs) throws SQLException {
        Room room = new Room();
        room.setRoomId(rs.getString("room_id"));
        room.setRoomType(rs.getString("room_type"));
        room.setCapacity(rs.getInt("capacity"));
        room.setCurrentOccupancy(rs.getInt("current_occupancy"));
        room.setStatus(rs.getString("status"));
        room.setPricePerMonth(rs.getBigDecimal("price_per_month"));
        room.setCreatedAt(rs.getTimestamp("created_at"));
        return room;
    }
}
