package controller;

import model.User;
import model.Voucher;
import modelDAO.VoucherDAO;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@WebServlet(name = "VoucherManagementController", urlPatterns = {"/VoucherManagementController"})
public class VoucherManagementController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Xử lý chung cho cả GET và POST
    protected void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Kiểm tra quyền truy cập: chỉ Admin mới được phép quản lý voucher
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loggedUser") == null) {
            // Nếu chưa đăng nhập, chuyển hướng về trang đăng nhập
            response.sendRedirect("jsp/login.jsp");
            return;
        }
        User loggedUser = (User) session.getAttribute("loggedUser");
        if (!"ADMIN".equalsIgnoreCase(loggedUser.getRole())) {
            // Nếu user không phải Admin, hiển thị trang lỗi
            request.setAttribute("errorMessage", "Access denied. Only admins can manage vouchers.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/error.jsp");
            dispatcher.forward(request, response);
            return;
        }
        
        if (request.getMethod().equalsIgnoreCase("GET")) {
            doGetProcess(request, response);
        } else {
            doPostProcess(request, response);
        }
    }
    
    // GET: Hiển thị form tạo mới hoặc cập nhật voucher
    private void doGetProcess(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String voucherIdStr = request.getParameter("voucherId");
        if (voucherIdStr != null && !voucherIdStr.trim().isEmpty()) {
            // Nếu voucherId tồn tại, load voucher để cập nhật
            int voucherId = Integer.parseInt(voucherIdStr);
            VoucherDAO voucherDAO = new VoucherDAO();
            Voucher voucher = voucherDAO.getVoucherById(voucherId);
            request.setAttribute("voucher", voucher);
        }
        // Forward tới form tạo/cập nhật voucher
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/voucherForm.jsp");
        dispatcher.forward(request, response);
    }
    
    // POST: Xử lý lưu dữ liệu tạo mới hoặc cập nhật voucher
    private void doPostProcess(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Lấy dữ liệu từ form
        String voucherIdStr = request.getParameter("voucherId");
        String voucherCode = request.getParameter("voucherCode");
        String description = request.getParameter("description");
        String discountPercentStr = request.getParameter("discountPercent");
        String category = request.getParameter("category");
        
        // Chuyển đổi discountPercent sang BigDecimal
        BigDecimal discountPercent = BigDecimal.ZERO;
        if (discountPercentStr != null && !discountPercentStr.trim().isEmpty()) {
            try {
                discountPercent = new BigDecimal(discountPercentStr);
            } catch (NumberFormatException e) {
                request.setAttribute("errorMessage", "Invalid discount percent format.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/voucherForm.jsp");
                dispatcher.forward(request, response);
                return;
            }
        }
        
        VoucherDAO voucherDAO = new VoucherDAO();
        Voucher voucher = new Voucher();
        // Nếu voucherId tồn tại => cập nhật, ngược lại tạo mới
        if (voucherIdStr != null && !voucherIdStr.trim().isEmpty()) {
            voucher.setVoucherId(Integer.parseInt(voucherIdStr));
        }
        voucher.setVoucherCode(voucherCode);
        voucher.setDescription(description);
        voucher.setDiscountPercent(discountPercent);
        voucher.setCategory(category);
        // Thiết lập trạng thái mặc định là "Active"
        voucher.setStatus("Active");
        
        boolean success;
        if (voucherIdStr != null && !voucherIdStr.trim().isEmpty()) {
            // Cập nhật voucher
            success = voucherDAO.updateVoucher(voucher);
        } else {
            // Tạo mới voucher
            List<Voucher> vouchers = voucherDAO.getAllVouchers();
            voucher.setVoucherId(vouchers.size());
            success = voucherDAO.insertVoucher(voucher);
        }
        
        if (success) {
            // Nếu lưu thành công, chuyển hướng đến trang quản lý voucher (thông qua MainController)
            response.sendRedirect("MainController?action=voucher");
        } else {
            request.setAttribute("errorMessage", "Error saving voucher. Please try again.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/voucherForm.jsp");
            dispatcher.forward(request, response);
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        process(request, response);
    }
}
