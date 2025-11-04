package controller;

import modelDAO.SupportRequestDAO;
import model.SupportRequest;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "SupportRequestController", urlPatterns = {"/SupportRequestController"})
public class SupportRequestController extends HttpServlet {

    private static final String LIST_PAGE = "/jsp/listRequests.jsp";
    private static final String ERROR_PAGE = "/jsp/error.jsp";

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Đảm bảo xử lý UTF-8
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        String role = session != null ? (String) session.getAttribute("ROLE") : null;
        String username = session != null ? (String) session.getAttribute("USERNAME") : null;
        String action = request.getParameter("action");

        if (role == null || username == null) {
            // Chưa đăng nhập
            request.setAttribute("ERROR", "Vui lòng đăng nhập để sử dụng chức năng này!");
            request.getRequestDispatcher(ERROR_PAGE).forward(request, response);
            return;
        }

        // Chuẩn hóa role
        role = role.trim().toUpperCase();
        SupportRequestDAO dao = new SupportRequestDAO();

        try {
            switch (action) {

                // 🟢 TẠO MỚI YÊU CẦU
                case "Create": {
                    if (!"CUSTOMER".equals(role)) {
                        request.setAttribute("ERROR", "Chỉ khách hàng mới được phép tạo yêu cầu hỗ trợ!");
                        request.getRequestDispatcher(ERROR_PAGE).forward(request, response);
                        return;
                    }

                    SupportRequest req = new SupportRequest();
                    req.setTitle(request.getParameter("title"));
                    req.setDescription(request.getParameter("description"));
                    req.setPriority(request.getParameter("priority"));
                    req.setCreatedBy(username);

                    boolean ok = dao.createRequest(req);
                    if (!ok) {
                        request.setAttribute("ERROR", "Tiêu đề bị trùng trong cùng ngày hoặc dữ liệu không hợp lệ!");
                    }

                    // ✅ Sau khi tạo → quay lại servlet để load danh sách mới
                    response.sendRedirect(request.getContextPath() + "/SupportRequestController");
                    break;
                }

                // 🟡 CẬP NHẬT TRẠNG THÁI
                case "UpdateStatus": {
                    if (!("ADMIN".equals(role) || "STAFF".equals(role))) {
                        request.setAttribute("ERROR", "Bạn không có quyền cập nhật trạng thái!");
                        request.getRequestDispatcher(ERROR_PAGE).forward(request, response);
                        return;
                    }

                    int id = Integer.parseInt(request.getParameter("id"));
                    String status = request.getParameter("status");

                    boolean ok = dao.updateStatus(id, status);
                    if (!ok) {
                        System.err.println("[WARN] Không thể cập nhật trạng thái request_id=" + id);
                        request.setAttribute("ERROR", "Không thể cập nhật trạng thái (chuyển sai luồng hoặc lỗi DB).");
                    } else {
                        System.out.println("[INFO] Cập nhật trạng thái thành công cho request_id=" + id);
                    }

                    // ✅ Quay lại servlet để refresh danh sách
                    response.sendRedirect(request.getContextPath() + "/SupportRequestController");
                    break;
                }

                // 🔴 XÓA YÊU CẦU
                case "Delete": {
                    if (!"ADMIN".equals(role)) {
                        request.setAttribute("ERROR", "Chỉ Admin mới được phép xóa yêu cầu!");
                        request.getRequestDispatcher(ERROR_PAGE).forward(request, response);
                        return;
                    }

                    int id = Integer.parseInt(request.getParameter("id"));
                    String reason = request.getParameter("reason");

                    boolean ok = dao.deleteRequest(id, reason, username);
                    if (!ok) {
                        System.err.println("[WARN] Xóa không thành công request_id=" + id);
                        request.setAttribute("ERROR", "Không đủ điều kiện hoặc quyền để xóa yêu cầu!");
                    } else {
                        System.out.println("[INFO] Đã xóa yêu cầu request_id=" + id);
                    }

                    // ✅ Load lại list mới
                    response.sendRedirect(request.getContextPath() + "/SupportRequestController");
                    break;
                }

                // ❓ Mặc định
                default:
                    response.sendRedirect(request.getContextPath() + "/SupportRequestController");
                    break;
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Lỗi xử lý yêu cầu: " + e.getMessage());
            request.getRequestDispatcher(ERROR_PAGE).forward(request, response);
        }
    }

    // 📋 HIỂN THỊ DANH SÁCH
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);
        String role = session != null ? (String) session.getAttribute("ROLE") : null;
        String username = session != null ? (String) session.getAttribute("USERNAME") : null;

        SupportRequestDAO dao = new SupportRequestDAO();

        try {
            List<SupportRequest> list;

            if ("CUSTOMER".equalsIgnoreCase(role)) {
                list = dao.getRequestsByUser(username);
            } else {
                list = dao.getAllRequests();
            }

            request.setAttribute("LIST_REQUESTS", list);
            request.getRequestDispatcher(LIST_PAGE).forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("errorMessage", "Không thể tải danh sách yêu cầu: " + e.getMessage());
            request.getRequestDispatcher(ERROR_PAGE).forward(request, response);
        }
    }
}
