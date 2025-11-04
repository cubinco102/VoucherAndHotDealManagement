/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Cấu hình kết nối tới database SQL Server
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=VoucherHotDealDB";
    private static final String USER = "sa";     // Thay bằng username của bạn
    private static final String PASSWORD = "12345"; // Thay bằng password của bạn

    // Nạp driver SQL Server JDBC
    static {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            System.out.println("Không tìm thấy SQL Server JDBC Driver!");
            e.printStackTrace();
        }
    }

    // Phương thức lấy kết nối tới database
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
