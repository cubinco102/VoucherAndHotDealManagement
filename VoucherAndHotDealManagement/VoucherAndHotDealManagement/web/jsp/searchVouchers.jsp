<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.Voucher" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Search Vouchers</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/searchVouchers.css">
</head>

<body class="search-voucher-page">
        <jsp:include page="../include/dashboard-sidebar.jsp"/>

    <%-- Include background --%>
    <jsp:include page="/include/background.jsp"/>

    <%-- Container chính để nội dung không bị che --%>
    <div class="search-voucher-container">
        <h1 class="search-voucher-title">Search Vouchers</h1>

        <!-- Button to create new voucher -->
        <div>
            <a href="MainController?action=saveVoucher" class="search-voucher-create-btn">Create New Voucher</a>
        </div>
        <br>

        <!-- Form for searching vouchers -->
        <form action="MainController" method="get" class="search-voucher-form">
            <!-- Hidden input để chỉ định action là 'voucher' để chuyển đến VoucherController -->
            <input type="hidden" name="action" value="voucher">

            <label for="category">Category:</label>
            <input type="text" id="category" name="category" placeholder="e.g., Fashion, Electronics" class="search-voucher-input">
            <br><br>

            <label for="status">Status:</label>
            <select id="status" name="status" class="search-voucher-select">
                <option value="">--Select Status--</option>
                <option value="Active">Active</option>
                <option value="Inactive">Inactive</option>
                <option value="Expired">Expired</option>
            </select>
            <br><br>

            <input type="submit" value="Search" class="search-voucher-submit">
        </form>

        <hr>

        <h2>Voucher Results</h2>
        <table class="search-voucher-table">
            <tr>
                <th>Voucher Code</th>
                <th>Discount Percent</th>
                <th>Category</th>
                <th>Status</th>
                <th>Actions</th>
            </tr>
            <%
                List<Voucher> vouchers = (List<Voucher>) request.getAttribute("vouchers");
                if (vouchers != null && !vouchers.isEmpty()) {
                    for (Voucher voucher : vouchers) {
            %>
            <tr>
                <td><%= voucher.getVoucherCode() %></td>
                <td><%= voucher.getDiscountPercent() %></td>
                <td><%= voucher.getCategory() %></td>
                <td><%= voucher.getStatus() %></td>
                <td>
                    <!-- Nút Edit chuyển hướng đến VoucherManagementController kèm voucherId -->
                    <a href="MainController?action=saveVoucher&voucherId=<%= voucher.getVoucherId() %>" class="search-voucher-edit-btn">Edit</a>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="5">No vouchers found.</td>
            </tr>
            <%
                }
            %>
        </table>

        <br>
        <a href="${pageContext.request.contextPath}/MainController?action=dashboard" class="search-voucher-back">Back to Dashboard</a>
    </div>
</body>
</html>
