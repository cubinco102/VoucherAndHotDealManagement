package controller;

import model.HotDeal;
import model.User;
import modelDAO.HotDealDAO;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

@WebServlet(name = "HotDealManagementController", urlPatterns = {"/HotDealManagementController"})
public class HotDealManagementController extends HttpServlet {

    private static final long serialVersionUID = 1L;
    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");

    protected void process(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
    HttpSession session = request.getSession(false);
    if (session == null || session.getAttribute("loggedUser") == null) {
        response.sendRedirect("jsp/login.jsp");
        return;
    }

    User loggedUser = (User) session.getAttribute("loggedUser");
    if (!"ADMIN".equalsIgnoreCase(loggedUser.getRole())) {
        request.setAttribute("errorMessage", "Access denied. Only admins can manage hot deals.");
        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/error.jsp");
        dispatcher.forward(request, response);
        return;
    }

    String action = (String)request.getAttribute("action");

    // **Chỉnh sửa: Xử lý `deactivate` mà không cần kiểm tra phương thức GET**
    if ("deactivate".equalsIgnoreCase(action)) {
        deactivateHotDeal(request, response);
        return; // **Dừng xử lý sau khi deactivate**
    } 

    // Chỉ xử lý `doGetProcess()` nếu không phải "deactivate"
    if ("GET".equalsIgnoreCase(request.getMethod())) {
        doGetProcess(request, response);
    } else {
        doPostProcess(request, response);
    }
}


    // Chức năng Edit (Cập nhật Hot Deal)
    private void doGetProcess(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String dealIdStr = request.getParameter("dealId");

        if (dealIdStr != null && !dealIdStr.trim().isEmpty()) {
            try {
                int dealId = Integer.parseInt(dealIdStr);
                HotDealDAO hotDealDAO = new HotDealDAO();
                HotDeal hotDeal = hotDealDAO.getHotDealById(dealId);
                request.setAttribute("hotDeal", hotDeal);
            } catch (NumberFormatException e) {
                request.setAttribute("errorMessage", "Invalid deal ID format.");
            }
        }

        RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/hotDealForm.jsp");
        dispatcher.forward(request, response);
    }

    // Chức năng Update (Cập nhật Hot Deal)
    private void doPostProcess(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String dealIdStr = request.getParameter("dealId");
        String dealName = request.getParameter("dealName");
        String description = request.getParameter("description");
        String discountAmountStr = request.getParameter("discountAmount");
        String category = request.getParameter("category");
        String expirationDateStr = request.getParameter("expirationDate");

        if (dealName == null || dealName.trim().isEmpty() ||
            category == null || category.trim().isEmpty() ||
            discountAmountStr == null || discountAmountStr.trim().isEmpty() ||
            expirationDateStr == null || expirationDateStr.trim().isEmpty()) {
            request.setAttribute("errorMessage", "All fields are required.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/hotDealForm.jsp");
            dispatcher.forward(request, response);
            return;
        }

        HotDealDAO hotDealDAO = new HotDealDAO();
        HotDeal hotDeal = new HotDeal();

        try {
            int dealId = 0;
            if (dealIdStr != null && !dealIdStr.trim().isEmpty()) {
                dealId = Integer.parseInt(dealIdStr);
            } else {
                List<HotDeal> hotDeals = hotDealDAO.getAllHotDeals();
                dealId = hotDeals.size() + 1; 
            }
            hotDeal.setDealId(dealId);
            hotDeal.setDealName(dealName);
            hotDeal.setDescription(description);

            BigDecimal discountAmount = new BigDecimal(discountAmountStr);
            hotDeal.setDiscountAmount(discountAmount);
            hotDeal.setCategory(category);

            Date expirationDate = DATE_FORMAT.parse(expirationDateStr);
            hotDeal.setExpirationDate(expirationDate);

            Date currentDate = new Date();
            hotDeal.setStatus(expirationDate.before(currentDate) ? "Expired" : "Active");

            boolean success;
            if (dealIdStr != null && !dealIdStr.trim().isEmpty()) {
                success = hotDealDAO.updateHotDeal(hotDeal);
            } else {
                success = hotDealDAO.insertHotDeal(hotDeal);
            }

            if (success) {
                response.sendRedirect("MainController?action=hotdeal");
            } else {
                request.setAttribute("errorMessage", "Error saving hot deal. Please try again.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/hotDealForm.jsp");
                dispatcher.forward(request, response);
            }

        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid discount amount format.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/hotDealForm.jsp");
            dispatcher.forward(request, response);
        } catch (ParseException e) {
            request.setAttribute("errorMessage", "Invalid expiration date format. Use yyyy-MM-dd.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/hotDealForm.jsp");
            dispatcher.forward(request, response);
        } catch (Exception e) {
            request.setAttribute("errorMessage", "Unexpected error. Please contact support.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/error.jsp");
            dispatcher.forward(request, response);
        }
    }

    // Chức năng Deactivate (Vô hiệu hóa Hot Deal)
    private void deactivateHotDeal(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String dealIdStr = request.getParameter("dealId");

        if (dealIdStr != null && !dealIdStr.trim().isEmpty()) {
            try {
                int dealId = Integer.parseInt(dealIdStr);
                HotDealDAO hotDealDAO = new HotDealDAO();
                boolean success = hotDealDAO.deactivateHotDeal(dealId);

                if (success) {
                    response.sendRedirect("MainController?action=hotdeal");
                } else {
                    request.setAttribute("errorMessage", "Error deactivating hot deal.");
                    RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/error.jsp");
                    dispatcher.forward(request, response);
                }
            } catch (NumberFormatException e) {
                request.setAttribute("errorMessage", "Invalid deal ID format.");
                RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/error.jsp");
                dispatcher.forward(request, response);
            }
        } else {
            request.setAttribute("errorMessage", "Deal ID is required.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("jsp/error.jsp");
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
