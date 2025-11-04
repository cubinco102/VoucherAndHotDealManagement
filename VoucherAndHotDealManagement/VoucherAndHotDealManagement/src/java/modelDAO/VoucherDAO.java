/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelDAO;

import model.Voucher;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoucherDAO extends BaseDAO {

    public VoucherDAO() {
        super();
    }

    // Tạo mới một voucher
    public boolean insertVoucher(Voucher voucher) {
        String sql = "INSERT INTO tblVouchers(voucher_id, voucher_code, Description, discount_percent, Category, Status) VALUES(?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, voucher.getVoucherId());
            ps.setString(2, voucher.getVoucherCode());
            ps.setString(3, voucher.getDescription());
            ps.setBigDecimal(4, voucher.getDiscountPercent());
            ps.setString(5, voucher.getCategory());
            ps.setString(6, voucher.getStatus());
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy thông tin voucher theo voucher_id
    public Voucher getVoucherById(int voucherId) {
        String sql = "SELECT * FROM tblVouchers WHERE voucher_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, voucherId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Voucher voucher = new Voucher();
                voucher.setVoucherId(rs.getInt("voucher_id"));
                voucher.setVoucherCode(rs.getString("voucher_code"));
                voucher.setDescription(rs.getString("Description"));
                voucher.setDiscountPercent(rs.getBigDecimal("discount_percent"));
                voucher.setCategory(rs.getString("Category"));
                voucher.setStatus(rs.getString("Status"));
                return voucher;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Phương thức tìm kiếm voucher theo Category và Status
    public List<Voucher> searchVouchers(String category, String status) {
        List<Voucher> vouchers = new ArrayList<>();
        String sql = "SELECT * FROM tblVouchers WHERE 1=1";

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
                Voucher voucher = new Voucher();
                voucher.setVoucherId(rs.getInt("voucher_id"));
                voucher.setVoucherCode(rs.getString("voucher_code"));
                voucher.setDescription(rs.getString("Description"));
                voucher.setDiscountPercent(rs.getBigDecimal("discount_percent"));
                voucher.setCategory(rs.getString("Category"));
                voucher.setStatus(rs.getString("Status"));
                vouchers.add(voucher);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vouchers;
    }

    // Cập nhật thông tin voucher
    public boolean updateVoucher(Voucher voucher) {
        String sql = "UPDATE tblVouchers SET voucher_code = ?, Description = ?, discount_percent = ?, Category = ?, Status = ? WHERE voucher_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, voucher.getVoucherCode());
            ps.setString(2, voucher.getDescription());
            ps.setBigDecimal(3, voucher.getDiscountPercent());
            ps.setString(4, voucher.getCategory());
            ps.setString(5, voucher.getStatus());
            ps.setInt(6, voucher.getVoucherId());
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // "Xóa" voucher bằng cách cập nhật trạng thái thành 'Inactive'
    public boolean deactivateVoucher(int voucherId) {
        String sql = "UPDATE tblVouchers SET Status = 'Inactive' WHERE voucher_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, voucherId);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy danh sách tất cả voucher
    public List<Voucher> getAllVouchers() {
        List<Voucher> vouchers = new ArrayList<>();
        String sql = "SELECT * FROM tblVouchers";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Voucher voucher = new Voucher();
                voucher.setVoucherId(rs.getInt("voucher_id"));
                voucher.setVoucherCode(rs.getString("voucher_code"));
                voucher.setDescription(rs.getString("Description"));
                voucher.setDiscountPercent(rs.getBigDecimal("discount_percent"));
                voucher.setCategory(rs.getString("Category"));
                voucher.setStatus(rs.getString("Status"));
                vouchers.add(voucher);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return vouchers;
    }

   
}
