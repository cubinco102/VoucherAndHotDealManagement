<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.Voucher" %>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Voucher Form</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/voucherForm.css">
</head>
<body class="voucher-form-page">
    <jsp:include page="/include/dashboard-sidebar.jsp"/>
    <%-- Include background --%>
    <jsp:include page="/include/background.jsp"/>

    <%
        // Lấy thông tin người dùng từ session
        User loggedUser = (User) session.getAttribute("loggedUser");
        // Kiểm tra xem người dùng có phải Admin không
        if (loggedUser == null || !"Admin".equalsIgnoreCase(loggedUser.getRole())) {
    %>
        <h1>Access Denied</h1>
        <p>You do not have permission to access this page.</p>
    <%
        } else {
            // Nếu là Admin, hiển thị form tạo/cập nhật voucher
            Voucher voucher = (Voucher) request.getAttribute("voucher");
            String formTitle = (voucher != null) ? "Update Voucher" : "Create New Voucher";
    %>

    <div class="voucher-form-container">
        <h1 class="voucher-form-title"><%= formTitle %></h1>

        <%-- Hiển thị lỗi nếu có --%>
        <% 
            String errorMessage = (String) request.getAttribute("errorMessage"); 
            if (errorMessage != null) { 
        %>
            <div style="color: red;"><%= errorMessage %></div>
        <% 
            } 
        %>

        <form action="MainController" method="post">
            <!-- Hidden input để chỉ định action -->
            <input type="hidden" name="action" value="saveVoucher">
            
            <% if (voucher != null) { %>
                <!-- Nếu cập nhật, gửi kèm voucherId -->
                <input type="hidden" name="voucherId" value="<%= voucher.getVoucherId() %>">
            <% } %>
            
            <label for="voucherCode">Voucher Code:</label>
            <input type="text" id="voucherCode" name="voucherCode" value="<%= (voucher != null ? voucher.getVoucherCode() : "") %>" required>

            <label for="description">Description:</label>
            <textarea id="description" name="description" rows="4"><%= (voucher != null ? voucher.getDescription() : "") %></textarea>

            <label for="discountPercent">Discount Percent:</label>
            <input type="text" id="discountPercent" name="discountPercent" value="<%= (voucher != null ? voucher.getDiscountPercent() : "") %>" required>

            <label for="category">Category:</label>
            <input type="text" id="category" name="category" value="<%= (voucher != null ? voucher.getCategory() : "") %>" required>

            <input type="submit" value="Save Voucher" class="voucher-form-submit">
        </form>
    </div>
    <%
        } // end else (Admin)
    %>
</body>
</html>
