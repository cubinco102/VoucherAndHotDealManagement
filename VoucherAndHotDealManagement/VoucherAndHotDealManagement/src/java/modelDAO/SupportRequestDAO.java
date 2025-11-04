package modelDAO;

import dbutil.DatabaseConnection;
import model.SupportRequest;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SupportRequestDAO {

    // ============================
    // 🟢 CREATE - Tạo yêu cầu mới
    // ============================
    public boolean createRequest(SupportRequest req) {
        String checkSql = "SELECT COUNT(*) FROM tblSupportRequests WHERE title = ? AND created_by = ? AND CAST(created_date AS DATE) = CAST(GETDATE() AS DATE)";
        String insertSql = "INSERT INTO tblSupportRequests(title, description, status, priority, created_by, created_date) VALUES (?, ?, N'Mới', ?, ?, GETDATE())";

        try ( Connection conn = DatabaseConnection.getConnection();  PreparedStatement psCheck = conn.prepareStatement(checkSql);  PreparedStatement psInsert = conn.prepareStatement(insertSql)) {

            psCheck.setString(1, req.getTitle());
            psCheck.setString(2, req.getCreatedBy());
            ResultSet rs = psCheck.executeQuery();
            if (rs.next() && rs.getInt(1) > 0) {
                System.out.println("[DAO] ⚠️ Tiêu đề đã tồn tại trong ngày");
                return false;
            }

            psInsert.setString(1, req.getTitle());
            psInsert.setString(2, req.getDescription());
            psInsert.setString(3, req.getPriority());
            psInsert.setString(4, req.getCreatedBy());

            int rows = psInsert.executeUpdate();
            System.out.println("[DAO] ✅ Tạo yêu cầu mới: " + rows);
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] ❌ Lỗi createRequest: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // ============================
    // 🟡 UPDATE - Cập nhật trạng thái
    // ============================
    public boolean updateStatus(int id, String newStatus) {
        try ( Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            String currentSql = "SELECT status FROM tblSupportRequests WHERE request_id = ?";
            PreparedStatement psCurrent = conn.prepareStatement(currentSql);
            psCurrent.setInt(1, id);
            ResultSet rs = psCurrent.executeQuery();

            if (!rs.next()) {
                System.out.println("[DAO] ⚠️ Không tìm thấy yêu cầu ID=" + id);
                return false;
            }

            String current = rs.getString("status");
            System.out.println("[DAO] Trạng thái hiện tại: " + current + " -> " + newStatus);

            // Kiểm tra luồng hợp lệ (Mới → Đang xử lý → Đã giải quyết)
            boolean valid = false;
            if ("Mới".equalsIgnoreCase(current) && "Đang xử lý".equalsIgnoreCase(newStatus)) {
                valid = true;
            }
            if ("Đang xử lý".equalsIgnoreCase(current) && "Đã giải quyết".equalsIgnoreCase(newStatus)) {
                valid = true;
            }
            if ("AdminOverride".equalsIgnoreCase(newStatus)) {
                valid = true; // admin có thể override
            }
            if (!valid) {
                System.out.println("[DAO] ⚠️ Chuyển trạng thái không hợp lệ!");
                return false;
            }

            String updateSql = "UPDATE tblSupportRequests SET status = ?, updated_date = GETDATE() WHERE request_id = ?";
            PreparedStatement ps = conn.prepareStatement(updateSql);
            ps.setNString(1, newStatus); // dùng NString để hỗ trợ UTF-8 (SQL Server)
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            conn.commit();

            System.out.println("[DAO] ✅ Update thành công " + rows + " bản ghi.");
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] ❌ Lỗi updateStatus: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // ============================
    // 🔴 DELETE - Xóa yêu cầu
    // ============================
    public boolean deleteRequest(int id, String reason, String username) {
        try ( Connection conn = DatabaseConnection.getConnection()) {

            conn.setAutoCommit(false);

            String checkSql = "SELECT status, DATEDIFF(DAY, created_date, GETDATE()) AS days FROM tblSupportRequests WHERE request_id = ?";
            PreparedStatement psCheck = conn.prepareStatement(checkSql);
            psCheck.setInt(1, id);
            ResultSet rs = psCheck.executeQuery();

            if (!rs.next()) {
                System.out.println("[DAO] ⚠️ Không tìm thấy yêu cầu ID=" + id);
                return false;
            }

            String status = rs.getString("status");
            int days = rs.getInt("days");

            if (!"Đã giải quyết".equalsIgnoreCase(status) || days < 14) {
                System.out.println("[DAO] ⚠️ Chỉ có thể xóa yêu cầu đã giải quyết sau 14 ngày.");
                return false;
            }

            if (reason == null || reason.trim().isEmpty()) {
                System.out.println("[DAO] ⚠️ Thiếu lý do xóa.");
                return false;
            }

            String deleteSql = "DELETE FROM tblSupportRequests WHERE request_id = ?";
            PreparedStatement ps = conn.prepareStatement(deleteSql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            conn.commit();

            System.out.println("[DAO] 🗑️ Xóa thành công " + rows + " bản ghi.");
            return rows > 0;

        } catch (SQLException e) {
            System.err.println("[DAO] ❌ Lỗi deleteRequest: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // ============================
    // 📋 GET ALL
    // ============================
    public List<SupportRequest> getAllRequests() {
        List<SupportRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM tblSupportRequests ORDER BY created_date DESC";

        try ( Connection conn = DatabaseConnection.getConnection();  PreparedStatement ps = conn.prepareStatement(sql);  ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(extract(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO] ❌ Lỗi getAllRequests: " + e.getMessage());
        }
        return list;
    }

    // ============================
    // 📋 GET BY USER
    // ============================
    public List<SupportRequest> getRequestsByUser(String username) {
        List<SupportRequest> list = new ArrayList<>();
        String sql = "SELECT * FROM tblSupportRequests WHERE created_by = ? ORDER BY created_date DESC";

        try ( Connection conn = DatabaseConnection.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(extract(rs));
            }
        } catch (SQLException e) {
            System.err.println("[DAO] ❌ Lỗi getRequestsByUser: " + e.getMessage());
        }
        return list;
    }

    // ============================
    // 📋 GET BY ID
    // ============================
    public SupportRequest getRequestById(int id) {
        String sql = "SELECT * FROM tblSupportRequests WHERE request_id = ?";
        try ( Connection conn = DatabaseConnection.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return extract(rs);
            }

        } catch (SQLException e) {
            System.err.println("[DAO] ❌ Lỗi getRequestById: " + e.getMessage());
        }
        return null;
    }

    // ============================
    // 🔧 Helper
    // ============================
    private SupportRequest extract(ResultSet rs) throws SQLException {
        SupportRequest r = new SupportRequest();
        r.setRequestId(rs.getInt("request_id"));
        r.setTitle(rs.getString("title"));
        r.setDescription(rs.getString("description"));
        r.setStatus(rs.getString("status"));
        r.setPriority(rs.getString("priority"));
        r.setCreatedBy(rs.getString("created_by"));
        r.setCreatedDate(rs.getTimestamp("created_date"));
        r.setUpdatedDate(rs.getTimestamp("updated_date"));
        return r;
    }
}
