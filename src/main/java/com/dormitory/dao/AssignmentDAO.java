package com.dormitory.dao;

import com.dormitory.model.RoomAssignment;
import com.dormitory.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class xử lý thao tác database cho RoomAssignment
 * Hỗ trợ xếp phòng, chuyển phòng, trả phòng
 */
public class AssignmentDAO {

    /**
     * Lấy tất cả lịch sử xếp phòng (kèm thông tin sinh viên và phòng)
     * @return danh sách xếp phòng
     */
    public List<RoomAssignment> getAll() {
        List<RoomAssignment> list = new ArrayList<>();
        String sql = "SELECT ra.*, s.full_name as student_name, r.room_type " +
                     "FROM room_assignments ra " +
                     "JOIN students s ON ra.student_id = s.student_id " +
                     "JOIN rooms r ON ra.room_id = r.room_id " +
                     "ORDER BY ra.status DESC, ra.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                RoomAssignment a = mapResultSetToAssignment(rs);
                a.setStudentName(rs.getString("student_name"));
                a.setRoomType(rs.getString("room_type"));
                list.add(a);
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR AssignmentDAO.getAll: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy danh sách xếp phòng đang active
     * @return danh sách active
     */
    public List<RoomAssignment> getActiveAssignments() {
        List<RoomAssignment> list = new ArrayList<>();
        String sql = "SELECT ra.*, s.full_name as student_name, r.room_type " +
                     "FROM room_assignments ra " +
                     "JOIN students s ON ra.student_id = s.student_id " +
                     "JOIN rooms r ON ra.room_id = r.room_id " +
                     "WHERE ra.status = 'ACTIVE' " +
                     "ORDER BY ra.room_id, ra.created_at";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                RoomAssignment a = mapResultSetToAssignment(rs);
                a.setStudentName(rs.getString("student_name"));
                a.setRoomType(rs.getString("room_type"));
                list.add(a);
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR AssignmentDAO.getActiveAssignments: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy assignment theo ID
     * @param id assignment ID
     * @return RoomAssignment hoặc null
     */
    public RoomAssignment getById(int id) {
        String sql = "SELECT ra.*, s.full_name as student_name, r.room_type " +
                     "FROM room_assignments ra " +
                     "JOIN students s ON ra.student_id = s.student_id " +
                     "JOIN rooms r ON ra.room_id = r.room_id " +
                     "WHERE ra.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    RoomAssignment a = mapResultSetToAssignment(rs);
                    a.setStudentName(rs.getString("student_name"));
                    a.setRoomType(rs.getString("room_type"));
                    return a;
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR AssignmentDAO.getById: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Kiểm tra sinh viên đã có phòng active chưa
     * @param studentId MSSV
     * @return RoomAssignment active hoặc null
     */
    public RoomAssignment getActiveByStudent(String studentId) {
        String sql = "SELECT ra.*, s.full_name as student_name, r.room_type " +
                     "FROM room_assignments ra " +
                     "JOIN students s ON ra.student_id = s.student_id " +
                     "JOIN rooms r ON ra.room_id = r.room_id " +
                     "WHERE ra.student_id = ? AND ra.status = 'ACTIVE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    RoomAssignment a = mapResultSetToAssignment(rs);
                    a.setStudentName(rs.getString("student_name"));
                    a.setRoomType(rs.getString("room_type"));
                    return a;
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR AssignmentDAO.getActiveByStudent: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Xếp sinh viên vào phòng (tạo assignment mới)
     * @param assignment đối tượng xếp phòng
     * @return true nếu thành công
     */
    public boolean assignStudent(RoomAssignment assignment) {
        String sql = "INSERT INTO room_assignments (student_id, room_id, start_date, status) " +
                     "VALUES (?, ?, ?, 'ACTIVE')";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, assignment.getStudentId());
            ps.setString(2, assignment.getRoomId());
            ps.setDate(3, assignment.getStartDate());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR AssignmentDAO.assignStudent: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Trả phòng: cập nhật assignment thành INACTIVE
     * @param id assignment ID
     * @param endDate ngày trả phòng
     * @return true nếu thành công
     */
    public boolean releaseRoom(int id, Date endDate) {
        String sql = "UPDATE room_assignments SET status = 'INACTIVE', end_date = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, endDate);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR AssignmentDAO.releaseRoom: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Deactivate tất cả assignment active của sinh viên
     * @param studentId MSSV
     * @param endDate ngày kết thúc
     * @return true nếu thành công
     */
    public boolean deactivateByStudent(String studentId, Date endDate) {
        String sql = "UPDATE room_assignments SET status = 'INACTIVE', end_date = ? " +
                     "WHERE student_id = ? AND status = 'ACTIVE'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, endDate);
            ps.setString(2, studentId);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR AssignmentDAO.deactivateByStudent: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Map ResultSet thành RoomAssignment object
     */
    private RoomAssignment mapResultSetToAssignment(ResultSet rs) throws SQLException {
        RoomAssignment a = new RoomAssignment();
        a.setId(rs.getInt("id"));
        a.setStudentId(rs.getString("student_id"));
        a.setRoomId(rs.getString("room_id"));
        a.setStartDate(rs.getDate("start_date"));
        a.setEndDate(rs.getDate("end_date"));
        a.setStatus(rs.getString("status"));
        a.setCreatedAt(rs.getTimestamp("created_at"));
        return a;
    }
}
