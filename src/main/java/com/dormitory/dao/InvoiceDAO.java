package com.dormitory.dao;

import com.dormitory.model.Invoice;
import com.dormitory.utils.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * DAO class xử lý thao tác database cho Invoice
 * Hỗ trợ CRUD đầy đủ, thanh toán, thống kê
 */
public class InvoiceDAO {

    /**
     * Lấy tất cả hóa đơn (kèm tên sinh viên)
     * @return danh sách hóa đơn
     */
    public List<Invoice> getAll() {
        List<Invoice> list = new ArrayList<>();
        String sql = "SELECT i.*, s.full_name as student_name FROM invoices i " +
                     "JOIN students s ON i.student_id = s.student_id " +
                     "ORDER BY i.created_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Invoice inv = mapResultSetToInvoice(rs);
                inv.setStudentName(rs.getString("student_name"));
                list.add(inv);
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.getAll: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy hóa đơn theo ID
     * @param id ID hóa đơn
     * @return Invoice hoặc null
     */
    public Invoice getById(int id) {
        String sql = "SELECT i.*, s.full_name as student_name FROM invoices i " +
                     "JOIN students s ON i.student_id = s.student_id " +
                     "WHERE i.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Invoice inv = mapResultSetToInvoice(rs);
                    inv.setStudentName(rs.getString("student_name"));
                    return inv;
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.getById: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Thêm hóa đơn mới
     * @param invoice đối tượng hóa đơn
     * @return true nếu thành công
     */
    public boolean insert(Invoice invoice) {
        String sql = "INSERT INTO invoices (student_id, room_id, room_fee, electric_fee, water_fee, " +
                     "total_amount, payment_status, invoice_date, due_date) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Tính tổng tiền
            invoice.calculateTotal();

            ps.setString(1, invoice.getStudentId());
            ps.setString(2, invoice.getRoomId());
            ps.setBigDecimal(3, invoice.getRoomFee());
            ps.setBigDecimal(4, invoice.getElectricFee());
            ps.setBigDecimal(5, invoice.getWaterFee());
            ps.setBigDecimal(6, invoice.getTotalAmount());
            ps.setString(7, invoice.getPaymentStatus());
            ps.setDate(8, invoice.getInvoiceDate());
            ps.setDate(9, invoice.getDueDate());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.insert: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật hóa đơn
     * @param invoice đối tượng hóa đơn
     * @return true nếu thành công
     */
    public boolean update(Invoice invoice) {
        String sql = "UPDATE invoices SET student_id = ?, room_id = ?, room_fee = ?, " +
                     "electric_fee = ?, water_fee = ?, total_amount = ?, payment_status = ?, " +
                     "invoice_date = ?, due_date = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            invoice.calculateTotal();

            ps.setString(1, invoice.getStudentId());
            ps.setString(2, invoice.getRoomId());
            ps.setBigDecimal(3, invoice.getRoomFee());
            ps.setBigDecimal(4, invoice.getElectricFee());
            ps.setBigDecimal(5, invoice.getWaterFee());
            ps.setBigDecimal(6, invoice.getTotalAmount());
            ps.setString(7, invoice.getPaymentStatus());
            ps.setDate(8, invoice.getInvoiceDate());
            ps.setDate(9, invoice.getDueDate());
            ps.setInt(10, invoice.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.update: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Xóa hóa đơn
     * @param id ID hóa đơn
     * @return true nếu thành công
     */
    public boolean delete(int id) {
        String sql = "DELETE FROM invoices WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.delete: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đánh dấu đã thanh toán
     * @param id ID hóa đơn
     * @return true nếu thành công
     */
    public boolean markAsPaid(int id) {
        String sql = "UPDATE invoices SET payment_status = 'DA_THANH_TOAN' WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.markAsPaid: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đếm số hóa đơn chưa thanh toán
     * @return số lượng
     */
    public int getUnpaidCount() {
        String sql = "SELECT COUNT(*) FROM invoices WHERE payment_status = 'CHUA_THANH_TOAN'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.getUnpaidCount: " + e.getMessage());
        }
        return 0;
    }

    /**
     * Tính tổng doanh thu (đã thanh toán)
     * @return tổng doanh thu
     */
    public BigDecimal getTotalRevenue() {
        String sql = "SELECT COALESCE(SUM(total_amount), 0) FROM invoices WHERE payment_status = 'DA_THANH_TOAN'";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) return rs.getBigDecimal(1);
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.getTotalRevenue: " + e.getMessage());
        }
        return BigDecimal.ZERO;
    }

    /**
     * Lấy danh sách hóa đơn theo mã sinh viên
     */
    public List<Invoice> getByStudentId(String studentId) {
        List<Invoice> list = new ArrayList<>();
        String sql = "SELECT i.*, s.full_name as student_name " +
                     "FROM invoices i " +
                     "JOIN students s ON i.student_id = s.student_id " +
                     "WHERE i.student_id = ? " +
                     "ORDER BY i.invoice_date DESC";
                     
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
             
            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Invoice inv = mapResultSetToInvoice(rs);
                    inv.setStudentName(rs.getString("student_name"));
                    list.add(inv);
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.getByStudentId: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy doanh thu theo tháng (dùng cho biểu đồ)
     * @return Map<String, BigDecimal> với key là "YYYY-MM"
     */
    public Map<String, BigDecimal> getRevenueByMonth() {
        Map<String, BigDecimal> result = new LinkedHashMap<>();
        String sql = "SELECT DATE_FORMAT(invoice_date, '%Y-%m') as month, " +
                     "SUM(total_amount) as revenue FROM invoices " +
                     "WHERE payment_status = 'DA_THANH_TOAN' " +
                     "GROUP BY DATE_FORMAT(invoice_date, '%Y-%m') " +
                     "ORDER BY month DESC LIMIT 6";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                result.put(rs.getString("month"), rs.getBigDecimal("revenue"));
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR InvoiceDAO.getRevenueByMonth: " + e.getMessage());
            e.printStackTrace();
        }
        return result;
    }

    /**
     * Map ResultSet thành Invoice object
     */
    private Invoice mapResultSetToInvoice(ResultSet rs) throws SQLException {
        Invoice inv = new Invoice();
        inv.setId(rs.getInt("id"));
        inv.setStudentId(rs.getString("student_id"));
        inv.setRoomId(rs.getString("room_id"));
        inv.setRoomFee(rs.getBigDecimal("room_fee"));
        inv.setElectricFee(rs.getBigDecimal("electric_fee"));
        inv.setWaterFee(rs.getBigDecimal("water_fee"));
        inv.setTotalAmount(rs.getBigDecimal("total_amount"));
        inv.setPaymentStatus(rs.getString("payment_status"));
        inv.setInvoiceDate(rs.getDate("invoice_date"));
        inv.setDueDate(rs.getDate("due_date"));
        inv.setCreatedAt(rs.getTimestamp("created_at"));
        return inv;
    }
}
