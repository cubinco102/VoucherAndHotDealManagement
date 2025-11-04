package controller;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(name = "MainController", urlPatterns = {"/MainController"})
public class MainController extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Các hằng số định danh trang view mặc định
    private static final String HOME_PAGE = "jsp/home.jsp";
    private static final String ERROR_PAGE = "jsp/error.jsp";
    private static final String DASH_PAGE = "jsp/dashboard.jsp";
    private static final String DEAL_PAGE = "jsp/hotDealForm.jsp";

    // Các hằng số định danh tên các controller chức năng
    private static final String LOGIN_CONTROLLER = "/LoginController";
    private static final String LOGOUT_CONTROLLER = "/LogoutController";
    private static final String VOUCHER_CONTROLLER = "/VoucherController"; // Hiển thị danh sách voucher
    private static final String HOTDEAL_CONTROLLER = "/HotDealController";
    private static final String HOTDEAL_MANAGEMENT_CONTROLLER = "/HotDealManagementController";
    // Thêm case cho Create/Update Voucher
    private static final String SAVE_VOUCHER_CONTROLLER = "/VoucherManagementController";
    // Thêm mới module Support Request
    private static final String SUPPORT_REQUEST_CONTROLLER = "/SupportRequestController";

    // Phương thức xử lý chung cho tất cả các request
    protected void process(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String action = request.getParameter("action");
        String url = null;

        if (action == null || action.trim().isEmpty()) {
            url = HOME_PAGE;
        } else {
            switch (action.toLowerCase()) {
                case "login":
                    url = LOGIN_CONTROLLER;
                    break;
                case "logout":
                    url = LOGOUT_CONTROLLER;
                    break;
                case "voucher":
                    url = VOUCHER_CONTROLLER;
                    break;
                case "hotdeal":
                    url = HOTDEAL_CONTROLLER;
                    break;
                // Xử lý Create/Update Voucher
                case "savevoucher":
                    url = SAVE_VOUCHER_CONTROLLER;
                    break;
                case "dashboard":
                    url = DASH_PAGE;
                    break;
                case "savehotdeal":
                    url = HOTDEAL_MANAGEMENT_CONTROLLER;
                    break;
                case "deactivatehotdeal":
                    request.setAttribute("action", "deactivate");
                    url = HOTDEAL_MANAGEMENT_CONTROLLER;
                    break;
                // ✅ Thêm case gọi SupportRequestController
                case "supportrequest":
                    url = SUPPORT_REQUEST_CONTROLLER;
                    break;

                case "createrequest":
                    url = "/jsp/createRequest.jsp";
                    break;

                case "deleterequest":
                    url = "/jsp/deleteRequest.jsp";
                    break;

                case "updatestatus":
                    url = "/jsp/updateStatus.jsp";
                    break;

                case "requestdetails":
                    url = "/jsp/requestDetails.jsp";
                    break;

                default:
                    url = ERROR_PAGE;
                    break;
            }
        }
        RequestDispatcher dispatcher = request.getRequestDispatcher(url);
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
