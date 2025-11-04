package controller;

import model.User;
import modelDAO.UserDAO;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Xử lý chung cho GET và POST
    protected void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        // Lấy thông tin đăng nhập từ form
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // Kiểm tra đầu vào
        if (username == null || password == null || username.trim().isEmpty() || password.trim().isEmpty()) {
            request.setAttribute("errorMessage", "Vui lòng nhập đầy đủ username và password!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");
            dispatcher.forward(request, response);
            return;
        }

        // Lấy thông tin người dùng từ DB
        UserDAO userDAO = new UserDAO();
        User user = userDAO.getUserByUsername(username);

        // Kiểm tra thông tin đăng nhập
        if (user == null || !user.getPassword().equals(password)) {
            request.setAttribute("errorMessage", "Username hoặc password không đúng!");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/login.jsp");
            dispatcher.forward(request, response);
        } else {
            // Đăng nhập thành công
            HttpSession session = request.getSession();
            session.setAttribute("loggedUser", user);

            // ✅ Thêm các thuộc tính riêng để Dashboard JSP đọc được
            session.setAttribute("USERNAME", user.getUsername());
            session.setAttribute("ROLE", user.getRole().toUpperCase()); // chuẩn hóa role để so sánh ổn định

            // ✅ Chuyển hướng đến Dashboard
            response.sendRedirect("jsp/dashboard.jsp");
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
