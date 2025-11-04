<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="model.HotDeal" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hot Deal Form</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/hotDealForm.css">
</head>
<body class="hotdeal-form-page">
    <jsp:include page="/include/dashboard-sidebar.jsp"/>
    <jsp:include page="/include/background.jsp"/>
    
    <%
        HotDeal hotDeal = (HotDeal) request.getAttribute("hotDeal");
        String formTitle = (hotDeal != null) ? "Update Hot Deal" : "Create New Hot Deal";
    %>

    <div class="hotdeal-form-container">
        <h1 class="hotdeal-form-title"><%= formTitle %></h1>

        <%-- Hiển thị lỗi nếu có --%>
        <% String errorMessage = (String) request.getAttribute("errorMessage");
           if (errorMessage != null) { %>
            <div class="hotdeal-error-message"><%= errorMessage %></div>
        <% } %>

        <form action="MainController" method="post">
            <input type="hidden" name="action" value="savehotdeal">
            
            <% if (hotDeal != null) { %>
                <input type="hidden" name="dealId" value="<%= hotDeal.getDealId() %>">
            <% } %>
            
            <label for="dealName">Deal Name:</label>
            <input type="text" id="dealName" name="dealName" class="hotdeal-input" value="<%= (hotDeal != null ? hotDeal.getDealName() : "") %>" required>

            <label for="description">Description:</label>
            <textarea id="description" name="description" class="hotdeal-textarea" rows="4"><%= (hotDeal != null ? hotDeal.getDescription() : "") %></textarea>

            <label for="discountAmount">Discount Amount:</label>
            <input type="text" id="discountAmount" name="discountAmount" class="hotdeal-input" value="<%= (hotDeal != null ? hotDeal.getDiscountAmount() : "") %>" required>

            <label for="category">Category:</label>
            <input type="text" id="category" name="category" class="hotdeal-input" value="<%= (hotDeal != null ? hotDeal.getCategory() : "") %>" required>

            <label for="expirationDate">Expiration Date (yyyy-MM-dd):</label>
            <input type="text" id="expirationDate" name="expirationDate" class="hotdeal-input" value="<%= (hotDeal != null && hotDeal.getExpirationDate() != null ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(hotDeal.getExpirationDate()) : "") %>" required>

            <input type="submit" value="Save Hot Deal" class="hotdeal-submit">
        </form>
    </div>
</body>
</html>
