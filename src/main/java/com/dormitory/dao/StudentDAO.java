package com.dormitory.dao;

import com.dormitory.model.Student;
import com.dormitory.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO class xử lý thao tác database cho Student
 * Hỗ trợ CRUD đầy đủ, tìm kiếm, phân trang
 */
public class StudentDAO {

    /**
     * Lấy tất cả sinh viên
     * @return danh sách sinh viên
     */
    public List<Student> getAll() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.*, r.room_type FROM students s " +
                     "LEFT JOIN rooms r ON s.room_id = r.room_id " +
                     "ORDER BY s.student_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student s = mapResultSetToStudent(rs);
                s.setRoomType(rs.getString("room_type"));
                list.add(s);
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.getAll: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy sinh viên theo MSSV
     * @param studentId mã số sinh viên
     * @return Student object hoặc null
     */
    public Student getById(String studentId) {
        String sql = "SELECT s.*, r.room_type FROM students s " +
                     "LEFT JOIN rooms r ON s.room_id = r.room_id " +
                     "WHERE s.student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = mapResultSetToStudent(rs);
                    s.setRoomType(rs.getString("room_type"));
                    return s;
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.getById: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Thêm sinh viên mới
     * @param student đối tượng sinh viên
     * @return true nếu thành công
     */
    public boolean insert(Student student) {
        String sql = "INSERT INTO students (student_id, full_name, gender, birth_date, phone, email, room_id) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getStudentId());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getGender());
            ps.setDate(4, student.getBirthDate());
            ps.setString(5, student.getPhone());
            ps.setString(6, student.getEmail());
            if (student.getRoomId() != null && !student.getRoomId().isEmpty()) {
                ps.setString(7, student.getRoomId());
            } else {
                ps.setNull(7, Types.VARCHAR);
            }

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.insert: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Cập nhật thông tin sinh viên
     * @param student đối tượng sinh viên
     * @return true nếu thành công
     */
    public boolean update(Student student) {
        String sql = "UPDATE students SET full_name = ?, gender = ?, birth_date = ?, " +
                     "phone = ?, email = ?, room_id = ? WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, student.getFullName());
            ps.setString(2, student.getGender());
            ps.setDate(3, student.getBirthDate());
            ps.setString(4, student.getPhone());
            ps.setString(5, student.getEmail());
            if (student.getRoomId() != null && !student.getRoomId().isEmpty()) {
                ps.setString(6, student.getRoomId());
            } else {
                ps.setNull(6, Types.VARCHAR);
            }
            ps.setString(7, student.getStudentId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.update: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Xóa sinh viên theo MSSV
     * @param studentId mã số sinh viên
     * @return true nếu thành công
     */
    public boolean delete(String studentId) {
        String sql = "DELETE FROM students WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, studentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.delete: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Tìm kiếm sinh viên theo tên hoặc MSSV
     * @param keyword từ khóa tìm kiếm
     * @return danh sách sinh viên khớp
     */
    public List<Student> search(String keyword) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.*, r.room_type FROM students s " +
                     "LEFT JOIN rooms r ON s.room_id = r.room_id " +
                     "WHERE s.student_id LIKE ? OR s.full_name LIKE ? OR s.phone LIKE ? " +
                     "ORDER BY s.student_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            String searchPattern = "%" + keyword + "%";
            ps.setString(1, searchPattern);
            ps.setString(2, searchPattern);
            ps.setString(3, searchPattern);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = mapResultSetToStudent(rs);
                    s.setRoomType(rs.getString("room_type"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.search: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Lấy danh sách sinh viên có phân trang
     * @param page số trang (bắt đầu từ 1)
     * @param pageSize số bản ghi mỗi trang
     * @return danh sách sinh viên
     */
    public List<Student> getByPage(int page, int pageSize) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.*, r.room_type FROM students s " +
                     "LEFT JOIN rooms r ON s.room_id = r.room_id " +
                     "ORDER BY s.student_id LIMIT ? OFFSET ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, pageSize);
            ps.setInt(2, (page - 1) * pageSize);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student s = mapResultSetToStudent(rs);
                    s.setRoomType(rs.getString("room_type"));
                    list.add(s);
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.getByPage: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Đếm tổng số sinh viên
     * @return tổng số
     */
    public int getTotalCount() {
        String sql = "SELECT COUNT(*) FROM students";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.getTotalCount: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }

    /**
     * Lấy danh sách sinh viên chưa có phòng
     * @return danh sách sinh viên
     */
    public List<Student> getStudentsWithoutRoom() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.*, NULL as room_type FROM students s WHERE s.room_id IS NULL " +
                     "ORDER BY s.student_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.getStudentsWithoutRoom: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Cập nhật phòng cho sinh viên
     * @param studentId MSSV
     * @param roomId mã phòng mới (null = trả phòng)
     * @return true nếu thành công
     */
    public boolean updateRoom(String studentId, String roomId) {
        String sql = "UPDATE students SET room_id = ? WHERE student_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            if (roomId != null && !roomId.isEmpty()) {
                ps.setString(1, roomId);
            } else {
                ps.setNull(1, Types.VARCHAR);
            }
            ps.setString(2, studentId);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.updateRoom: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đăng nhập sinh viên
     */
    public Student login(String studentId, String password) {
        String sql = "SELECT s.*, r.room_type FROM students s " +
                     "LEFT JOIN rooms r ON s.room_id = r.room_id " +
                     "WHERE s.student_id = ? AND s.password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, studentId);
            ps.setString(2, UserDAO.md5Hash(password));
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Student s = mapResultSetToStudent(rs);
                    s.setRoomType(rs.getString("room_type"));
                    return s;
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.login: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Cập nhật thông tin liên hệ sinh viên
     */
    public boolean updateContact(String studentId, String phone, String email) {
        String sql = "UPDATE students SET phone = ?, email = ? WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, phone);
            ps.setString(2, email);
            ps.setString(3, studentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.updateContact: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Đổi mật khẩu sinh viên
     */
    public boolean updatePassword(String studentId, String newPassword) {
        String sql = "UPDATE students SET password = ? WHERE student_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, UserDAO.md5Hash(newPassword));
            ps.setString(2, studentId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.updatePassword: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Lấy danh sách sinh viên theo mã phòng
     */
    public List<Student> getByRoomId(String roomId) {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE room_id = ? ORDER BY full_name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, roomId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapResultSetToStudent(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println(">> ERROR StudentDAO.getByRoomId: " + e.getMessage());
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Map ResultSet thành Student object
     */
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setStudentId(rs.getString("student_id"));
        student.setFullName(rs.getString("full_name"));
        student.setGender(rs.getString("gender"));
        student.setBirthDate(rs.getDate("birth_date"));
        student.setPhone(rs.getString("phone"));
        student.setEmail(rs.getString("email"));
        student.setPassword(rs.getString("password"));
        student.setRoomId(rs.getString("room_id"));
        student.setCreatedAt(rs.getTimestamp("created_at"));
        return student;
    }
}
