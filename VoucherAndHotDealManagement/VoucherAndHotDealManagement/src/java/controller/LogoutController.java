package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "LogoutController", urlPatterns = {"/LogoutController"})
public class LogoutController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Phương thức xử lý chung cho cả GET và POST
    protected void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Thiết lập content type cho response
        response.setContentType("text/html;charset=UTF-8");

        // Lấy session hiện tại, nếu có
        HttpSession session = request.getSession(false);
        if (session != null) {
            // Hủy session để đăng xuất
            session.invalidate();
        }
        
        // Chuyển hướng (redirect) về trang đăng nhập
        response.sendRedirect(request.getContextPath()+"/jsp/login.jsp");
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
