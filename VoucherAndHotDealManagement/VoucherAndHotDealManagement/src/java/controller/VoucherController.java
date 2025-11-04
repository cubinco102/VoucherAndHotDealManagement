package controller;

import model.Voucher;
import modelDAO.VoucherDAO;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "VoucherController", urlPatterns = {"/VoucherController"})
public class VoucherController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    
    // Phương thức xử lý chung cho cả GET và POST
    protected void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Thiết lập content type cho response
        response.setContentType("text/html;charset=UTF-8");
        
        // Lấy các tham số tìm kiếm từ request
        String category = request.getParameter("category");
        String status = request.getParameter("status");
        
        VoucherDAO voucherDAO = new VoucherDAO();
        List<Voucher> vouchers;
        
        // Nếu không có tham số tìm kiếm, có thể hiển thị tất cả voucher hoặc chỉ hiển thị form tìm kiếm
        if ((category == null || category.trim().isEmpty()) && (status == null || status.trim().isEmpty())) {
            // Ví dụ: hiển thị tất cả voucher
            vouchers = voucherDAO.getAllVouchers();
        } else {
            // Thực hiện tìm kiếm theo tham số truyền vào
            vouchers = voucherDAO.searchVouchers(category, status);
        }
        
        // Gán danh sách voucher vào request attribute để chuyển sang JSP
        request.setAttribute("vouchers", vouchers);
        
        // Forward request đến trang hiển thị kết quả tìm kiếm
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/searchVouchers.jsp");
        dispatcher.forward(request, response);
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
