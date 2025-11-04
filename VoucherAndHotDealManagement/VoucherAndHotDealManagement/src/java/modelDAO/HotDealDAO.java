/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelDAO;

import model.HotDeal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HotDealDAO extends BaseDAO {

    public HotDealDAO() {
        super();
    }

    // Tạo mới một hot deal
    public boolean insertHotDeal(HotDeal hotDeal) {
    String sql = "INSERT INTO tblHotDeals (deal_id, deal_name, Description, discount_amount, Category, Status, expiration_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
    try (PreparedStatement ps = conn.prepareStatement(sql)) {
        ps.setInt(1, hotDeal.getDealId()); // Sử dụng dealId đã được cấp từ controller
        ps.setString(2, hotDeal.getDealName());
        ps.setString(3, hotDeal.getDescription());
        ps.setBigDecimal(4, hotDeal.getDiscountAmount());
        ps.setString(5, hotDeal.getCategory());
        ps.setString(6, hotDeal.getStatus());
        ps.setDate(7, new java.sql.Date(hotDeal.getExpirationDate().getTime()));

        int rowsAffected = ps.executeUpdate();
        System.out.println("Insert success: " + (rowsAffected > 0));
        return rowsAffected > 0;
    } catch (SQLException e) {
        e.printStackTrace(); // In lỗi SQL ra console để debug
    }
    return false;
}


    // Lấy thông tin hot deal theo deal_id
    public HotDeal getHotDealById(int dealId) {
        String sql = "SELECT * FROM tblHotDeals WHERE deal_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dealId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                HotDeal hotDeal = new HotDeal();
                hotDeal.setDealId(rs.getInt("deal_id"));
                hotDeal.setDealName(rs.getString("deal_name"));
                hotDeal.setDescription(rs.getString("Description"));
                hotDeal.setDiscountAmount(rs.getBigDecimal("discount_amount"));
                hotDeal.setCategory(rs.getString("Category"));
                hotDeal.setStatus(rs.getString("Status"));
                hotDeal.setExpirationDate(rs.getDate("expiration_date"));
                return hotDeal;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Cập nhật thông tin hot deal
    public boolean updateHotDeal(HotDeal hotDeal) {
        String sql = "UPDATE tblHotDeals SET deal_name = ?, Description = ?, discount_amount = ?, Category = ?, Status = ?, expiration_date = ? WHERE deal_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, hotDeal.getDealName());
            ps.setString(2, hotDeal.getDescription());
            ps.setBigDecimal(3, hotDeal.getDiscountAmount());
            ps.setString(4, hotDeal.getCategory());
            ps.setString(5, hotDeal.getStatus());
            ps.setDate(6, new java.sql.Date(hotDeal.getExpirationDate().getTime()));
            ps.setInt(7, hotDeal.getDealId());
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // "Xóa" hot deal bằng cách cập nhật trạng thái thành 'Inactive'
    public boolean deactivateHotDeal(int dealId) {
        String sql = "UPDATE tblHotDeals SET Status = 'Inactive' WHERE deal_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, dealId);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy danh sách tất cả hot deal
    public List<HotDeal> getAllHotDeals() {
        List<HotDeal> hotDeals = new ArrayList<>();
        String sql = "SELECT * FROM tblHotDeals";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                HotDeal hotDeal = new HotDeal();
                hotDeal.setDealId(rs.getInt("deal_id"));
                hotDeal.setDealName(rs.getString("deal_name"));
                hotDeal.setDescription(rs.getString("Description"));
                hotDeal.setDiscountAmount(rs.getBigDecimal("discount_amount"));
                hotDeal.setCategory(rs.getString("Category"));
                hotDeal.setStatus(rs.getString("Status"));
                hotDeal.setExpirationDate(rs.getDate("expiration_date"));
                hotDeals.add(hotDeal);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hotDeals;
    }
    // Phương thức tìm kiếm hot deals theo Category và Status
    public List<HotDeal> searchHotDeals(String category, String status) {
        List<HotDeal> hotDeals = new ArrayList<>();
        String sql = "SELECT * FROM tblHotDeals WHERE 1=1";
        
        // Xây dựng câu truy vấn động dựa trên các tham số tìm kiếm
        if (category != null && !category.trim().isEmpty()) {
            sql += " AND Category = ?";
        }
        if (status != null && !status.trim().isEmpty()) {
            sql += " AND Status = ?";
        }
        
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            int paramIndex = 1;
            if (category != null && !category.trim().isEmpty()) {
                ps.setString(paramIndex++, category);
            }
            if (status != null && !status.trim().isEmpty()) {
                ps.setString(paramIndex++, status);
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                HotDeal hotDeal = new HotDeal();
                hotDeal.setDealId(rs.getInt("deal_id"));
                hotDeal.setDealName(rs.getString("deal_name"));
                hotDeal.setDescription(rs.getString("Description"));
                hotDeal.setDiscountAmount(rs.getBigDecimal("discount_amount"));
                hotDeal.setCategory(rs.getString("Category"));
                hotDeal.setStatus(rs.getString("Status"));
                hotDeal.setExpirationDate(rs.getDate("expiration_date"));
                hotDeals.add(hotDeal);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hotDeals;
    }
}

