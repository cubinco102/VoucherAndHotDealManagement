package controller;

import model.HotDeal;
import modelDAO.HotDealDAO;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(name = "HotDealController", urlPatterns = {"/HotDealController"})
public class HotDealController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Phương thức xử lý chung cho cả GET và POST
    protected void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Thiết lập content type cho response
        response.setContentType("text/html;charset=UTF-8");

        // Lấy tham số action
        String action = request.getParameter("action");

        // Kiểm tra nếu action là "hotdeal" thì thực hiện xử lý
        if ("hotdeal".equals(action)) {
            // Lấy tham số tìm kiếm từ request
            String category = request.getParameter("category");
            String status = request.getParameter("status");

            HotDealDAO hotDealDAO = new HotDealDAO();
            List<HotDeal> hotDeals;
            
            // Nếu không có tham số tìm kiếm thì hiển thị tất cả hot deals
            if ((category == null || category.trim().isEmpty()) && (status == null || status.trim().isEmpty())) {
                hotDeals = hotDealDAO.getAllHotDeals();
            } else {
                // Thực hiện tìm kiếm dựa theo tham số truyền vào
                hotDeals = hotDealDAO.searchHotDeals(category, status);
            }

            // Gán danh sách hot deals vào request attribute để chuyển sang JSP hiển thị
            request.setAttribute("hotDeals", hotDeals);

            // Forward request đến trang searchHotDeals.jsp
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/searchHotDeals.jsp");
            dispatcher.forward(request, response);
        } else {
            // Nếu action không phải hotdeal, có thể chuyển hướng về trang chủ hoặc báo lỗi
            response.sendRedirect("dashboard.jsp");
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
