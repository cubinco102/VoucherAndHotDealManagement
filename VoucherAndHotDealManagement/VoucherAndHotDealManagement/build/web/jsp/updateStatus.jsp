<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="modelDAO.SupportRequestDAO"%>
<%@page import="model.SupportRequest"%>
<%
    request.setCharacterEncoding("UTF-8");
    response.setCharacterEncoding("UTF-8");

    String role = (String) session.getAttribute("ROLE");
    String idParam = request.getParameter("id");
    SupportRequest req = null;

    if (idParam != null) {
        SupportRequestDAO dao = new SupportRequestDAO();
        try {
            req = dao.getRequestById(Integer.parseInt(idParam));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    if (req == null) {
%>
        <div class="alert alert-danger text-center mt-5">Không tìm thấy yêu cầu cần cập nhật.</div>
<%
        return;
    }
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Cập nhật trạng thái yêu cầu</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-4">
    <h3 class="text-center mb-4">Cập nhật trạng thái yêu cầu</h3>

    <form action="<%= request.getContextPath() %>/SupportRequestController" method="post">
        <input type="hidden" name="action" value="UpdateStatus">
        <input type="hidden" name="id" value="<%= req.getRequestId() %>">

        <div class="mb-3">
            <label class="form-label">Tiêu đề:</label>
            <input type="text" class="form-control" value="<%= req.getTitle() %>" readonly>
        </div>

        <div class="mb-3">
            <label class="form-label">Trạng thái hiện tại:</label>
            <input type="text" class="form-control" value="<%= req.getStatus() %>" readonly>
        </div>

        <div class="mb-3">
            <label class="form-label">Chọn trạng thái mới:</label>
            <select name="status" class="form-select" required>
                <%
                    String current = req.getStatus();
                    if ("ADMIN".equalsIgnoreCase(role)) {
                %>
                    <option value="Mới" <%= "Mới".equalsIgnoreCase(current) ? "selected" : "" %>>Mới</option>
                    <option value="Đang xử lý" <%= "Đang xử lý".equalsIgnoreCase(current) ? "selected" : "" %>>Đang xử lý</option>
                    <option value="Đã giải quyết" <%= "Đã giải quyết".equalsIgnoreCase(current) ? "selected" : "" %>>Đã giải quyết</option>
                <%
                    } else if ("STAFF".equalsIgnoreCase(role)) {
                        if ("Mới".equalsIgnoreCase(current)) {
                %>
                    <option value="Đang xử lý">Đang xử lý</option>
                <%
                        } else if ("Đang xử lý".equalsIgnoreCase(current)) {
                %>
                    <option value="Đã giải quyết">Đã giải quyết</option>
                <%
                        } else {
                %>
                    <option disabled>Không thể cập nhật thêm</option>
                <%
                        }
                    } else {
                %>
                    <option disabled>Bạn không có quyền cập nhật trạng thái</option>
                <%
                    }
                %>
            </select>
        </div>

        <div class="text-center">
            <button type="submit" class="btn btn-warning px-4">Cập nhật</button>
            <a href="<%= request.getContextPath() %>/SupportRequestController" class="btn btn-secondary px-4">Quay lại</a>
        </div>
    </form>
</div>
</body>
</html>
