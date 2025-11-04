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
        <div class="alert alert-danger text-center mt-5">Không tìm thấy yêu cầu cần xóa.</div>
<%
        return;
    }

    if (!"ADMIN".equalsIgnoreCase(role)) {
%>
        <div class="alert alert-warning text-center mt-5">Bạn không có quyền xóa yêu cầu này.</div>
<%
        return;
    }
%>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Xóa yêu cầu hỗ trợ</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
<div class="container mt-4">
    <h3 class="text-center text-danger mb-4">Xóa yêu cầu hỗ trợ</h3>

    <form action="<%= request.getContextPath() %>/SupportRequestController" method="post">
        <input type="hidden" name="action" value="Delete">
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
            <label class="form-label text-danger">Lý do xóa (bắt buộc):</label>
            <textarea name="reason" class="form-control" rows="3" required></textarea>
        </div>

        <div class="text-center">
            <button type="submit" class="btn btn-danger px-4">Xác nhận xóa</button>
            <a href="<%= request.getContextPath() %>/SupportRequestController" class="btn btn-secondary px-4">Hủy</a>
        </div>
    </form>
</div>
</body>
</html>
