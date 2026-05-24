package com.dormitory.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Model class đại diện cho phòng ký túc xá
 * Mapping với bảng 'rooms' trong database
 */
public class Room implements Serializable {
    private static final long serialVersionUID = 1L;

    private String roomId;          // Mã phòng
    private String roomType;        // Loại phòng (Phòng thường, Phòng VIP)
    private int capacity;           // Sức chứa tối đa
    private int currentOccupancy;   // Số người hiện tại
    private String status;          // Trạng thái: CON_CHO hoặc DAY
    private BigDecimal pricePerMonth; // Giá phòng/tháng
    private Timestamp createdAt;

    // Constructor mặc định
    public Room() {}

    // Constructor đầy đủ
    public Room(String roomId, String roomType, int capacity, int currentOccupancy,
                String status, BigDecimal pricePerMonth) {
        this.roomId = roomId;
        this.roomType = roomType;
        this.capacity = capacity;
        this.currentOccupancy = currentOccupancy;
        this.status = status;
        this.pricePerMonth = pricePerMonth;
    }

    // Getter & Setter
    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public int getCurrentOccupancy() { return currentOccupancy; }
    public void setCurrentOccupancy(int currentOccupancy) { this.currentOccupancy = currentOccupancy; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getPricePerMonth() { return pricePerMonth; }
    public void setPricePerMonth(BigDecimal pricePerMonth) { this.pricePerMonth = pricePerMonth; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    /**
     * Hiển thị trạng thái phòng dạng tiếng Việt
     */
    public String getStatusDisplay() {
        return "CON_CHO".equals(status) ? "Còn chỗ" : "Đầy";
    }

    /**
     * Tính số chỗ còn trống
     */
    public int getAvailableSlots() {
        return capacity - currentOccupancy;
    }

    /**
     * Kiểm tra phòng còn chỗ không
     */
    public boolean isAvailable() {
        return currentOccupancy < capacity;
    }

    @Override
    public String toString() {
        return "Room{roomId='" + roomId + "', type='" + roomType + "', status='" + status + "'}";
    }
}
