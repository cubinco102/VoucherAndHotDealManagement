/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelDAO;

import java.sql.Connection;
import java.sql.SQLException;
import dbutil.DatabaseConnection;

public abstract class BaseDAO {
    protected Connection conn;

    public BaseDAO() {
        try {
            // Sử dụng phương thức getConnection() để lấy kết nối từ DatabaseConnection
            conn = getConnection();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Phương thức này có thể override trong các lớp DAO con nếu cần tùy biến thêm hành vi kết nối.
    protected Connection getConnection() throws SQLException {
        return DatabaseConnection.getConnection();
    }
}

