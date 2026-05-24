package com.dormitory.dao;

import com.dormitory.model.MaintenanceRequest;
import com.dormitory.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MaintenanceRequestDAO {

    public List<MaintenanceRequest> getByStudentId(String studentId) {
        List<MaintenanceRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM maintenance_requests WHERE student_id = ? ORDER BY created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToRequest(rs));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<MaintenanceRequest> getAll() {
        List<MaintenanceRequest> list = new ArrayList<>();
        String sql = "SELECT m.*, s.full_name as student_name FROM maintenance_requests m " +
                     "JOIN students s ON m.student_id = s.student_id " +
                     "ORDER BY m.created_at DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                MaintenanceRequest req = mapResultSetToRequest(rs);
                req.setStudentName(rs.getString("student_name"));
                list.add(req);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean insert(MaintenanceRequest req) {
        String sql = "INSERT INTO maintenance_requests (student_id, room_id, title, description, status) VALUES (?, ?, ?, ?, 'PENDING')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, req.getStudentId());
            ps.setString(2, req.getRoomId());
            ps.setString(3, req.getTitle());
            ps.setString(4, req.getDescription());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updateStatus(int id, String status) {
        String sql = "UPDATE maintenance_requests SET status = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private MaintenanceRequest mapResultSetToRequest(ResultSet rs) throws SQLException {
        MaintenanceRequest req = new MaintenanceRequest();
        req.setId(rs.getInt("id"));
        req.setStudentId(rs.getString("student_id"));
        req.setRoomId(rs.getString("room_id"));
        req.setTitle(rs.getString("title"));
        req.setDescription(rs.getString("description"));
        req.setStatus(rs.getString("status"));
        req.setCreatedAt(rs.getTimestamp("created_at"));
        req.setUpdatedAt(rs.getTimestamp("updated_at"));
        return req;
    }
}
