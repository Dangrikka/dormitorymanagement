package com.dormitory.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Model class đại diện cho sinh viên
 * Mapping với bảng 'students' trong database
 */
public class Student implements Serializable {
    private static final long serialVersionUID = 1L;

    private String studentId;   // MSSV
    private String fullName;    // Họ tên
    private String gender;      // Giới tính: Nam/Nu
    private Date birthDate;     // Ngày sinh
    private String phone;       // SĐT
    private String email;       // Email
    private String password;    // Mật khẩu sinh viên
    private String roomId;      // Mã phòng đang ở
    private Timestamp createdAt;

    // Trường bổ sung (không lưu DB, dùng để hiển thị)
    private String roomType;

    // Constructor mặc định
    public Student() {}

    // Constructor đầy đủ
    public Student(String studentId, String fullName, String gender, Date birthDate,
                   String phone, String email, String roomId) {
        this.studentId = studentId;
        this.fullName = fullName;
        this.gender = gender;
        this.birthDate = birthDate;
        this.phone = phone;
        this.email = email;
        this.roomId = roomId;
    }

    // Getter & Setter
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public Date getBirthDate() { return birthDate; }
    public void setBirthDate(Date birthDate) { this.birthDate = birthDate; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    /**
     * Hiển thị giới tính dạng đẹp
     */
    public String getGenderDisplay() {
        return "Nam".equals(gender) ? "Nam" : "Nữ";
    }

    @Override
    public String toString() {
        return "Student{studentId='" + studentId + "', fullName='" + fullName + "'}";
    }
}
