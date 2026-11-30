package Database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Data {
    // Cấu hình SQL Server (đổi tên DB, user, password cho khớp máy của bạn)
    private static final String URL =
            "jdbc:sqlserver://localhost:1433;databaseName=SHOPQUANAO;encrypt=true;trustServerCertificate=true;";
    private static final String USER = "sa";
    private static final String PASSWORD = "123456";

    static {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Thiếu thư viện SQL Server JDBC Driver (.jar): " + e.getMessage(), e);
        }
    }

    private Data() {
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("Kết nối CSDL thành công: " + (conn != null && !conn.isClosed()));
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối JDBC: " + e.getMessage());
        }
    }
}