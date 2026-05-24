package com.dormitory.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Lớp tiện ích quản lý kết nối Database
 * Sử dụng Singleton pattern
 */
public class DBConnection {

    private static String URL;
    private static String USERNAME;
    private static String PASSWORD;
    private static String DRIVER;

    // Đọc cấu hình từ file db.properties khi class được load
    static {
        try (InputStream input = DBConnection.class.getClassLoader()
                    .getResourceAsStream("db.properties")) {
            Properties props = new Properties();

            if (input != null) {
                props.load(input);
                DRIVER = props.getProperty("db.driver");
                URL = props.getProperty("db.url");
                USERNAME = props.getProperty("db.username");
                PASSWORD = props.getProperty("db.password");

                // Đăng ký driver MySQL
                Class.forName(DRIVER);
                System.out.println(">> Database driver loaded successfully!");
            } else {
                System.err.println(">> ERROR: Không tìm thấy file db.properties!");
            }
        } catch (Exception e) {
            System.err.println(">> ERROR khi load database config: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Lấy kết nối đến database
     * @return Connection object
     * @throws SQLException nếu kết nối thất bại
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    /**
     * Đóng kết nối an toàn
     * @param conn Connection cần đóng
     */
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println(">> ERROR khi đóng connection: " + e.getMessage());
            }
        }
    }

    /**
     * Kiểm tra kết nối database
     * @return true nếu kết nối thành công
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.err.println(">> ERROR: Không thể kết nối database: " + e.getMessage());
            return false;
        }
    }
}
