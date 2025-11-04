<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.SupportRequest"%>
<!DOCTYPE html>
<html>
<head>
    <title>Danh sách yêu cầu hỗ trợ</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
    <div class="container mt-4">
        <h2 class="mb-3 text-center">Danh sách yêu cầu hỗ trợ</h2>

        <%
            String role = (String) session.getAttribute("ROLE");
            List<SupportRequest> list = (List<SupportRequest>) request.getAttribute("LIST_REQUESTS");
            if (list == null) {
                response.sendRedirect(request.getContextPath() + "/SupportRequestController");
                return;
            }
        %>

        <% if ("Customer".equals(role)) { %>
        <div class="d-flex justify-content-end mb-3">
            <!-- Link đến form tạo yêu cầu -->
            <a href="jsp/createRequest.jsp" class="btn btn-success">+ Tạo yêu cầu mới</a>
        </div>
        <% } %>

        <table class="table table-striped table-bordered align-middle">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Tiêu đề</th>
                    <th>Trạng thái</th>
                    <th>Độ ưu tiên</th>
                    <th>Người tạo</th>
                    <th>Ngày tạo</th>
                    <th class="text-center">Hành động</th>
                </tr>
            </thead>
            <tbody>
                <% if (list.isEmpty()) { %>
                    <tr><td colspan="7" class="text-center text-muted">Chưa có yêu cầu nào</td></tr>
                <% } else {
                    for (SupportRequest r : list) { %>
                    <tr>
                        <td><%= r.getRequestId() %></td>
                        <td><%= r.getTitle() %></td>
                        <td><%= r.getStatus() %></td>
                        <td><%= r.getPriority() %></td>
                        <td><%= r.getCreatedBy() %></td>
                        <td><%= r.getCreatedDate() %></td>
                        <td class="text-center">
                            <!-- Nút xem chi tiết -->
                            <a href="jsp/requestDetails.jsp?id=<%= r.getRequestId() %>" class="btn btn-sm btn-primary">Chi tiết</a>

                            <!-- Nút cập nhật trạng thái -->
                            <% if ("ADMIN".equals(role) || "Staff".equals(role)) { %>
                                <form action="jsp/updateStatus.jsp" method="get" class="d-inline">
                                    <input type="hidden" name="id" value="<%= r.getRequestId() %>">
                                    <button type="submit" class="btn btn-sm btn-warning">Cập nhật</button>
                                </form>
                            <% } %>

                            <!-- Nút xóa -->
                            <% if ("ADMIN".equals(role)) { %>
                                <form action="jsp/deleteRequest.jsp" method="get" class="d-inline">
                                    <input type="hidden" name="id" value="<%= r.getRequestId() %>">
                                    <button type="submit" class="btn btn-sm btn-danger" 
                                            onclick="return confirm('Bạn có chắc muốn xóa yêu cầu này?');">
                                        Xóa
                                    </button>
                                </form>
                            <% } %>
                        </td>
                    </tr>
                <% } } %>
            </tbody>
        </table>
    </div>
</body>
</html>
