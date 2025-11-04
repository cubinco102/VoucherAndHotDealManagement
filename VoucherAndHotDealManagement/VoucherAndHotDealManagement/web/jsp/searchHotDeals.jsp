<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="model.HotDeal" %>
<%@ page import="model.User" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Search Hot Deals</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/searchHotDeals.css">
</head>
<body class="search-hotdeal-page">
    <jsp:include page="/include/dashboard-sidebar.jsp"/>
    <jsp:include page="/include/background.jsp"/>
    
    <div class="search-hotdeal-container">
        <h1 class="search-hotdeal-title">Search Hot Deals</h1>

        <% 
            User loggedUser = (User) session.getAttribute("loggedUser");
            boolean isAdmin = (loggedUser != null && "Admin".equalsIgnoreCase(loggedUser.getRole()));
            if (isAdmin) { 
        %>
            <a href="<%= request.getContextPath() %>/MainController?action=savehotdeal" class="search-hotdeal-create-btn">Create New Hot Deal</a>
        <% } %>

        <form action="MainController" method="get" class="search-hotdeal-form">
            <input type="hidden" name="action" value="hotdeal">
            <label for="category">Category:</label>
            <input type="text" id="category" name="category" class="search-hotdeal-input" placeholder="e.g., Fashion, Electronics">
            
            <label for="status">Status:</label>
            <select id="status" name="status" class="search-hotdeal-select">
                <option value="">--Select Status--</option>
                <option value="Active">Active</option>
                <option value="Inactive">Inactive</option>
                <option value="Expired">Expired</option>
            </select>
            
            <input type="submit" value="Search" class="search-hotdeal-submit">
        </form>

        <h2 class="search-hotdeal-results-title">Hot Deal Results</h2>
        <table class="search-hotdeal-table">
            <tr>
                <th>Deal ID</th>
                <th>Deal Name</th>
                <th>Description</th>
                <th>Discount Amount</th>
                <th>Category</th>
                <th>Expiration Date</th>
                <th>Status</th>
                <% if (isAdmin) { %> <th>Actions</th> <% } %>
            </tr>
            <%
                List<HotDeal> hotdeals = (List<HotDeal>) request.getAttribute("hotDeals");
                if (hotdeals != null && !hotdeals.isEmpty()) {
                    for (HotDeal hotdeal : hotdeals) {
            %>
            <tr>
                <td><%= hotdeal.getDealId() %></td>
                <td><%= hotdeal.getDealName() %></td>
                <td><%= hotdeal.getDescription() %></td>
                <td><%= hotdeal.getDiscountAmount() %></td>
                <td><%= hotdeal.getCategory() %></td>
                <td><%= hotdeal.getExpirationDate() %></td>
                <td><%= hotdeal.getStatus() %></td>
                <% if (isAdmin) { %>
                <td>
                    <a href="MainController?action=savehotdeal&dealId=<%= hotdeal.getDealId()%>" class="search-hotdeal-edit-btn">Edit</a>
                    </br>
                    <a href="MainController?action=deactivatehotdeal&dealId=<%= hotdeal.getDealId()%>" class="search-hotdeal-deactivate-btn">Deactivate</a>
                </td>
                <% } %>
            </tr>
            <%
                }
            } else {
            %>
            <tr>
                <td colspan="<%= isAdmin ? 8 : 7%>">No hot deals found.</td>
            </tr>
            <%
                }
            %>
        </table>
    </div>
</body>
</html>
