<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>
<%@page import="model.SupportRequest"%>

<!DOCTYPE html>
<html lang="vi">
    <head>
        <meta charset="UTF-8">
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

            <%-- Nút tạo yêu cầu chỉ dành cho khách hàng --%>
            <% if ("CUSTOMER".equalsIgnoreCase(role)) {%>
            <div class="d-flex justify-content-end mb-3">
                <a href="<%= request.getContextPath()%>/jsp/createRequest.jsp" class="btn btn-success">+ Tạo yêu cầu mới</a>
            </div>
            <% } %>

            <table class="table table-striped table-bordered align-middle">
                <thead class="table-dark text-center">
                    <tr>
                        <th>ID</th>
                        <th>Tiêu đề</th>
                        <th>Trạng thái</th>
                        <th>Độ ưu tiên</th>
                        <th>Người tạo</th>
                        <th>Ngày tạo</th>
                        <th>Hành động</th>
                    </tr>
                </thead>

                <tbody class="text-center">
                    <%
                        for (SupportRequest r : list) {
                    %>
                    <tr>
                        <td><%= r.getRequestId()%></td>
                        <td><%= r.getTitle()%></td>
                        <td><%= r.getStatus()%></td>
                        <td><%= r.getPriority()%></td>
                        <td><%= r.getCreatedBy()%></td>
                        <td><%= r.getCreatedDate()%></td>

                        <td>
                            <!-- Nút xem chi tiết -->
                            <a href="<%= request.getContextPath()%>/jsp/requestDetails.jsp?id=<%= r.getRequestId()%>" 
                               class="btn btn-sm btn-primary">Chi tiết</a>

                            <!-- Nút cập nhật trạng thái -->
                            <% if ("ADMIN".equalsIgnoreCase(role) || "STAFF".equalsIgnoreCase(role)) {%>
                            <a href="<%= request.getContextPath()%>/jsp/updateStatus.jsp?id=<%= r.getRequestId()%>" 
                               class="btn btn-sm btn-warning">Cập nhật</a>
                            <% } %>

                            <!-- Nút xóa -->
                            <% if ("ADMIN".equalsIgnoreCase(role)) {%>
                            <a href="<%= request.getContextPath()%>/jsp/deleteRequest.jsp?id=<%= r.getRequestId()%>" 
                               class="btn btn-sm btn-danger">Xóa</a>
                            <% } %>
                        </td>
                    </tr>
                    <% }%>
                </tbody>
            </table>
        </div>
    </body>
</html>
