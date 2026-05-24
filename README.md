# 🏠 HỆ THỐNG QUẢN LÝ KÝ TÚC XÁ SINH VIÊN

## Giới thiệu

Đồ án **Quản lý Ký túc xá Sinh viên** được xây dựng bằng Java Web (JSP/Servlet), sử dụng kiến trúc MVC thuần, MySQL, JDBC và Bootstrap 5. Hệ thống hỗ trợ quản lý sinh viên, phòng ở, xếp phòng, hóa đơn và dashboard thống kê.

## Công nghệ sử dụng

| Thành phần | Công nghệ |
|---|---|
| Backend | Java Servlet 4.0, JSP, JSTL |
| Frontend | HTML5, CSS3, Bootstrap 5, JavaScript |
| Database | MySQL 8.0 |
| Kết nối DB | JDBC |
| Server | Apache Tomcat 9 |
| Build | Maven |
| Pattern | MVC, DAO |
| Charts | Chart.js |

## Yêu cầu hệ thống

- **JDK 11** trở lên
- **Apache Tomcat 9** trở lên
- **MySQL 8.0** trở lên
- **Maven 3.6** trở lên

## Hướng dẫn cài đặt

### 1. Tạo Database

Mở MySQL Workbench hoặc command line và chạy file SQL:

```sql
source database/dormitory_db.sql
```

Hoặc mở file `database/dormitory_db.sql` trong MySQL Workbench và Execute.

### 2. Cấu hình kết nối Database

Mở file `src/main/resources/db.properties` và chỉnh sửa:

```properties
db.url=jdbc:mysql://localhost:3306/dormitory_db?useSSL=false&serverTimezone=Asia/Ho_Chi_Minh&allowPublicKeyRetrieval=true&characterEncoding=UTF-8
db.username=root
db.password=your_password_here
```

### 3. Build Project

```bash
mvn clean package
```

### 4. Deploy lên Tomcat

Cách 1: Copy file `target/dormitory-management.war` vào thư mục `webapps` của Tomcat.

Cách 2: Deploy trực tiếp từ IDE (IntelliJ IDEA / Eclipse).

### 5. Truy cập hệ thống

Mở trình duyệt:
```
http://localhost:8080/dormitory-management/
```

## Tài khoản mặc định

| Vai trò | Username | Password |
|---|---|---|
| Admin | `admin` | `admin123` |
| Nhân viên | `nhanvien` | `nv123` |

## Chức năng hệ thống

### 1. 🔐 Đăng nhập / Đăng xuất
- Đăng nhập bằng username/password
- Session-based authentication
- Phân quyền Admin / Nhân viên

### 2. 👥 Quản lý Sinh viên
- Thêm / Sửa / Xóa sinh viên
- Tìm kiếm realtime
- Phân trang
- Thông tin: MSSV, Họ tên, Giới tính, Ngày sinh, SĐT, Email, Phòng

### 3. 🚪 Quản lý Phòng
- Thêm / Sửa / Xóa phòng
- Hiển thị trạng thái (Còn chỗ / Đầy)
- Progress bar sức chứa
- Card grid view

### 4. 🔄 Xếp phòng
- Xếp sinh viên vào phòng
- Chuyển phòng
- Trả phòng
- Kiểm tra phòng còn chỗ

### 5. 💰 Quản lý Hóa đơn
- Tạo / Sửa / Xóa hóa đơn
- Tiền phòng + Tiền điện + Tiền nước = Tổng tiền (tự tính)
- Thanh toán nhanh
- Trạng thái: Đã thanh toán / Chưa thanh toán

### 6. 📊 Dashboard
- Tổng sinh viên, Tổng phòng, Phòng trống, Chưa thanh toán
- Biểu đồ cột: Doanh thu theo tháng
- Biểu đồ tròn: Trạng thái phòng

## Cấu trúc Project

```
src/main/java/com/dormitory/
├── controller/     # Servlet Controllers
├── dao/           # Data Access Objects
├── model/         # JavaBean Models
├── utils/         # Tiện ích (DBConnection)
└── filter/        # Auth & Encoding Filters

src/main/webapp/
├── views/         # JSP Pages
├── includes/      # Shared components (sidebar, navbar, footer)
├── css/           # Custom CSS
├── js/            # JavaScript
└── WEB-INF/       # web.xml
```

## Thiết kế Database

- **users**: Tài khoản đăng nhập
- **students**: Thông tin sinh viên
- **rooms**: Thông tin phòng
- **room_assignments**: Lịch sử xếp phòng
- **invoices**: Hóa đơn

## Tác giả

Đồ án Quản lý Ký túc xá - Java Web JSP/Servlet

## License

MIT License
