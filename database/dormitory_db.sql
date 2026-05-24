-- ============================================
-- HỆ THỐNG QUẢN LÝ KÝ TÚC XÁ SINH VIÊN
-- Database: dormitory_db
-- MySQL 8.0+
-- ============================================

-- Tạo database
DROP DATABASE IF EXISTS dormitory_db;
CREATE DATABASE dormitory_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE dormitory_db;

-- ============================================
-- BẢNG 1: USERS (Tài khoản đăng nhập)
-- ============================================
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    full_name NVARCHAR(100) NOT NULL,
    role ENUM('ADMIN', 'NHANVIEN') NOT NULL DEFAULT 'NHANVIEN',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- ============================================
-- BẢNG 2: ROOMS (Phòng ký túc xá)
-- ============================================
CREATE TABLE rooms (
    room_id VARCHAR(10) PRIMARY KEY,
    room_type NVARCHAR(50) NOT NULL,
    capacity INT NOT NULL DEFAULT 4,
    current_occupancy INT NOT NULL DEFAULT 0,
    status ENUM('CON_CHO', 'DAY') NOT NULL DEFAULT 'CON_CHO',
    price_per_month DECIMAL(12, 0) NOT NULL DEFAULT 0,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_occupancy CHECK (current_occupancy >= 0 AND current_occupancy <= capacity)
) ENGINE=InnoDB;

-- ============================================
-- BẢNG 3: STUDENTS (Sinh viên)
-- ============================================
CREATE TABLE students (
    student_id VARCHAR(20) PRIMARY KEY,
    full_name NVARCHAR(100) NOT NULL,
    gender ENUM('Nam', 'Nu') NOT NULL,
    birth_date DATE NOT NULL,
    phone VARCHAR(15),
    email VARCHAR(100),
    room_id VARCHAR(10),
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_student_room FOREIGN KEY (room_id) REFERENCES rooms(room_id) ON DELETE SET NULL
) ENGINE=InnoDB;

-- ============================================
-- BẢNG 4: ROOM_ASSIGNMENTS (Xếp phòng)
-- ============================================
CREATE TABLE room_assignments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20) NOT NULL,
    room_id VARCHAR(10) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE,
    status ENUM('ACTIVE', 'INACTIVE') NOT NULL DEFAULT 'ACTIVE',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_assignment_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_assignment_room FOREIGN KEY (room_id) REFERENCES rooms(room_id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================
-- BẢNG 5: INVOICES (Hóa đơn)
-- ============================================
CREATE TABLE invoices (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id VARCHAR(20) NOT NULL,
    room_id VARCHAR(10) NOT NULL,
    room_fee DECIMAL(12, 0) NOT NULL DEFAULT 0,
    electric_fee DECIMAL(12, 0) NOT NULL DEFAULT 0,
    water_fee DECIMAL(12, 0) NOT NULL DEFAULT 0,
    total_amount DECIMAL(12, 0) NOT NULL DEFAULT 0,
    payment_status ENUM('CHUA_THANH_TOAN', 'DA_THANH_TOAN') NOT NULL DEFAULT 'CHUA_THANH_TOAN',
    invoice_date DATE NOT NULL,
    due_date DATE NOT NULL,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_invoice_student FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    CONSTRAINT fk_invoice_room FOREIGN KEY (room_id) REFERENCES rooms(room_id) ON DELETE CASCADE
) ENGINE=InnoDB;

-- ============================================
-- DỮ LIỆU MẪU
-- ============================================

-- Tài khoản (password đã hash MD5)
-- admin / admin123 => MD5: 0192023a7bbd73250516f069df18b500
-- nhanvien / nv123 => MD5: c4591b0685abe589bfbaac8fa53f89e0
INSERT INTO users (username, password, full_name, role) VALUES
('admin', '0192023a7bbd73250516f069df18b500', 'Quản trị viên', 'ADMIN'),
('nhanvien', 'c4591b0685abe589bfbaac8fa53f89e0', 'Nguyễn Văn Nhân', 'NHANVIEN');

-- Phòng ký túc xá
INSERT INTO rooms (room_id, room_type, capacity, current_occupancy, status, price_per_month) VALUES
('P101', 'Phòng thường', 4, 3, 'CON_CHO', 500000),
('P102', 'Phòng thường', 4, 4, 'DAY', 500000),
('P103', 'Phòng thường', 4, 2, 'CON_CHO', 500000),
('P201', 'Phòng VIP', 2, 1, 'CON_CHO', 1000000),
('P202', 'Phòng VIP', 2, 2, 'DAY', 1000000),
('P203', 'Phòng VIP', 2, 0, 'CON_CHO', 1000000),
('P301', 'Phòng thường', 6, 4, 'CON_CHO', 400000),
('P302', 'Phòng thường', 6, 0, 'CON_CHO', 400000);

-- Sinh viên
INSERT INTO students (student_id, full_name, gender, birth_date, phone, email, room_id) VALUES
('SV001', 'Nguyễn Văn An', 'Nam', '2003-05-15', '0901234567', 'an.nv@email.com', 'P101'),
('SV002', 'Trần Thị Bích', 'Nu', '2003-08-22', '0912345678', 'bich.tt@email.com', 'P101'),
('SV003', 'Lê Hoàng Cường', 'Nam', '2002-12-01', '0923456789', 'cuong.lh@email.com', 'P101'),
('SV004', 'Phạm Thị Dung', 'Nu', '2003-03-10', '0934567890', 'dung.pt@email.com', 'P102'),
('SV005', 'Hoàng Văn Em', 'Nam', '2003-07-25', '0945678901', 'em.hv@email.com', 'P102'),
('SV006', 'Ngô Thị Phương', 'Nu', '2002-11-30', '0956789012', 'phuong.nt@email.com', 'P102'),
('SV007', 'Đỗ Văn Giang', 'Nam', '2003-01-18', '0967890123', 'giang.dv@email.com', 'P102'),
('SV008', 'Vũ Thị Hà', 'Nu', '2003-09-05', '0978901234', 'ha.vt@email.com', 'P103'),
('SV009', 'Bùi Văn Kiên', 'Nam', '2002-06-14', '0989012345', 'kien.bv@email.com', 'P103'),
('SV010', 'Lý Thị Lan', 'Nu', '2003-04-20', '0990123456', 'lan.lt@email.com', 'P201'),
('SV011', 'Trương Văn Minh', 'Nam', '2003-02-28', '0901122334', 'minh.tv@email.com', 'P202'),
('SV012', 'Đặng Thị Ngọc', 'Nu', '2002-10-12', '0912233445', 'ngoc.dt@email.com', 'P202'),
('SV013', 'Cao Văn Phúc', 'Nam', '2003-06-08', '0923344556', 'phuc.cv@email.com', 'P301'),
('SV014', 'Mai Thị Quỳnh', 'Nu', '2003-11-17', '0934455667', 'quynh.mt@email.com', 'P301'),
('SV015', 'Hồ Văn Sơn', 'Nam', '2002-08-03', '0945566778', 'son.hv@email.com', 'P301'),
('SV016', 'Phan Thị Trang', 'Nu', '2003-12-25', '0956677889', 'trang.pt@email.com', 'P301');

-- Xếp phòng (trạng thái ACTIVE)
INSERT INTO room_assignments (student_id, room_id, start_date, status) VALUES
('SV001', 'P101', '2025-09-01', 'ACTIVE'),
('SV002', 'P101', '2025-09-01', 'ACTIVE'),
('SV003', 'P101', '2025-09-01', 'ACTIVE'),
('SV004', 'P102', '2025-09-01', 'ACTIVE'),
('SV005', 'P102', '2025-09-01', 'ACTIVE'),
('SV006', 'P102', '2025-09-01', 'ACTIVE'),
('SV007', 'P102', '2025-09-01', 'ACTIVE'),
('SV008', 'P103', '2025-09-01', 'ACTIVE'),
('SV009', 'P103', '2025-09-01', 'ACTIVE'),
('SV010', 'P201', '2025-09-01', 'ACTIVE'),
('SV011', 'P202', '2025-09-01', 'ACTIVE'),
('SV012', 'P202', '2025-09-01', 'ACTIVE'),
('SV013', 'P301', '2025-09-01', 'ACTIVE'),
('SV014', 'P301', '2025-09-01', 'ACTIVE'),
('SV015', 'P301', '2025-09-01', 'ACTIVE'),
('SV016', 'P301', '2025-09-01', 'ACTIVE');

-- Hóa đơn
INSERT INTO invoices (student_id, room_id, room_fee, electric_fee, water_fee, total_amount, payment_status, invoice_date, due_date) VALUES
('SV001', 'P101', 500000, 150000, 50000, 700000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV002', 'P101', 500000, 150000, 50000, 700000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV003', 'P101', 500000, 150000, 50000, 700000, 'CHUA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV004', 'P102', 500000, 180000, 60000, 740000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV005', 'P102', 500000, 180000, 60000, 740000, 'CHUA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV006', 'P102', 500000, 180000, 60000, 740000, 'CHUA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV007', 'P102', 500000, 180000, 60000, 740000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV008', 'P103', 500000, 120000, 40000, 660000, 'CHUA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV009', 'P103', 500000, 120000, 40000, 660000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV010', 'P201', 1000000, 200000, 80000, 1280000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV011', 'P202', 1000000, 200000, 80000, 1280000, 'CHUA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV012', 'P202', 1000000, 200000, 80000, 1280000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV013', 'P301', 400000, 100000, 30000, 530000, 'CHUA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV014', 'P301', 400000, 100000, 30000, 530000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV015', 'P301', 400000, 100000, 30000, 530000, 'CHUA_THANH_TOAN', '2025-10-01', '2025-10-15'),
('SV016', 'P301', 400000, 100000, 30000, 530000, 'DA_THANH_TOAN', '2025-10-01', '2025-10-15');

-- ============================================
-- INDEXES
-- ============================================
CREATE INDEX idx_student_name ON students(full_name);
CREATE INDEX idx_student_room ON students(room_id);
CREATE INDEX idx_invoice_student ON invoices(student_id);
CREATE INDEX idx_invoice_status ON invoices(payment_status);
CREATE INDEX idx_assignment_student ON room_assignments(student_id);
CREATE INDEX idx_assignment_status ON room_assignments(status);
