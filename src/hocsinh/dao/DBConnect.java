package hocsinh.dao;

import hocsinh.config.AppConfig;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBConnect {
    // Chuỗi kết nối
    public static final String connectionUrl = AppConfig.dbUrl();

    // Phương thức lấy kết nối đến cơ sở dữ liệu
    public static Connection getDBConnect() {
        Connection conn = null;
        try {
            // Tải driver
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            
            // Kết nối đến cơ sở dữ liệu
            conn = DriverManager.getConnection(connectionUrl, AppConfig.dbUser(), AppConfig.dbPassword());
            return conn;
        } catch (ClassNotFoundException e) {
            System.out.println("Error: Khong tim thay driver JDBC SQL Server " + e.getMessage());
        } catch (SQLException | IllegalStateException e) {
            System.out.println("Loi ket noi co so du lieu: " + e.getMessage());
        }
        return null;
    }
   
    
    // Phương thức main để kiểm tra kết nối
    public static void main(String[] args) {
        Connection conn = getDBConnect();
        if (conn != null) {
            System.out.println("Ket noi thanh cong!");
        } else {
            System.out.println("Ket noi that bai !");
        }
    }
    
}
