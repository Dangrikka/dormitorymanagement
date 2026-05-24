package com.dormitory.model;

import java.io.Serializable;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Model class đại diện cho việc xếp phòng
 * Mapping với bảng 'room_assignments' trong database
 */
public class RoomAssignment implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String studentId;   // MSSV
    private String roomId;      // Mã phòng
    private Date startDate;     // Ngày bắt đầu
    private Date endDate;       // Ngày kết thúc
    private String status;      // ACTIVE hoặc INACTIVE
    private Timestamp createdAt;

    // Trường bổ sung (dùng hiển thị, không lưu DB)
    private String studentName;
    private String roomType;

    // Constructor mặc định
    public RoomAssignment() {}

    // Constructor đầy đủ
    public RoomAssignment(int id, String studentId, String roomId,
                          Date startDate, Date endDate, String status) {
        this.id = id;
        this.studentId = studentId;
        this.roomId = roomId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }

    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    /**
     * Hiển thị trạng thái dạng tiếng Việt
     */
    public String getStatusDisplay() {
        return "ACTIVE".equals(status) ? "Đang ở" : "Đã trả";
    }

    @Override
    public String toString() {
        return "RoomAssignment{id=" + id + ", student='" + studentId + "', room='" + roomId + "'}";
    }
}
