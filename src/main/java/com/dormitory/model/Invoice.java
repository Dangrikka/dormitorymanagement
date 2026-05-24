package com.dormitory.model;

import java.io.Serializable;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * Model class đại diện cho hóa đơn
 * Mapping với bảng 'invoices' trong database
 */
public class Invoice implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String studentId;       // MSSV
    private String roomId;          // Mã phòng
    private BigDecimal roomFee;     // Tiền phòng
    private BigDecimal electricFee; // Tiền điện
    private BigDecimal waterFee;    // Tiền nước
    private BigDecimal totalAmount; // Tổng tiền
    private String paymentStatus;   // CHUA_THANH_TOAN / DA_THANH_TOAN
    private Date invoiceDate;       // Ngày lập hóa đơn
    private Date dueDate;           // Ngày hết hạn thanh toán
    private Timestamp createdAt;

    // Trường bổ sung (dùng hiển thị, không lưu DB)
    private String studentName;

    // Constructor mặc định
    public Invoice() {}

    // Constructor đầy đủ
    public Invoice(int id, String studentId, String roomId,
                   BigDecimal roomFee, BigDecimal electricFee, BigDecimal waterFee,
                   BigDecimal totalAmount, String paymentStatus,
                   Date invoiceDate, Date dueDate) {
        this.id = id;
        this.studentId = studentId;
        this.roomId = roomId;
        this.roomFee = roomFee;
        this.electricFee = electricFee;
        this.waterFee = waterFee;
        this.totalAmount = totalAmount;
        this.paymentStatus = paymentStatus;
        this.invoiceDate = invoiceDate;
        this.dueDate = dueDate;
    }

    // Getter & Setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getRoomId() { return roomId; }
    public void setRoomId(String roomId) { this.roomId = roomId; }

    public BigDecimal getRoomFee() { return roomFee; }
    public void setRoomFee(BigDecimal roomFee) { this.roomFee = roomFee; }

    public BigDecimal getElectricFee() { return electricFee; }
    public void setElectricFee(BigDecimal electricFee) { this.electricFee = electricFee; }

    public BigDecimal getWaterFee() { return waterFee; }
    public void setWaterFee(BigDecimal waterFee) { this.waterFee = waterFee; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public Date getInvoiceDate() { return invoiceDate; }
    public void setInvoiceDate(Date invoiceDate) { this.invoiceDate = invoiceDate; }

    public Date getDueDate() { return dueDate; }
    public void setDueDate(Date dueDate) { this.dueDate = dueDate; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    /**
     * Hiển thị trạng thái thanh toán dạng tiếng Việt
     */
    public String getPaymentStatusDisplay() {
        return "DA_THANH_TOAN".equals(paymentStatus) ? "Đã thanh toán" : "Chưa thanh toán";
    }

    /**
     * Tính tổng tiền tự động
     */
    public void calculateTotal() {
        if (roomFee != null && electricFee != null && waterFee != null) {
            this.totalAmount = roomFee.add(electricFee).add(waterFee);
        }
    }

    @Override
    public String toString() {
        return "Invoice{id=" + id + ", student='" + studentId + "', total=" + totalAmount + "}";
    }
}
