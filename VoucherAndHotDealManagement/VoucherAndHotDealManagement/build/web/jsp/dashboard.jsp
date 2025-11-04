<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Dashboard</title>
        <link rel="stylesheet" type="text/css" href="<%= request.getContextPath()%>/css/dashboard.css" defer >
    </head>
    <body class="dashboard-page">
        <%-- Include background --%>
        <jsp:include page="../include/background.jsp"/>

        <%
            // Lấy thông tin người dùng từ session
            String role = (String) session.getAttribute("ROLE");
            String username = (String) session.getAttribute("USERNAME");
        %>

        <div class="dashboard-container">
            <h1 class="dashboard-title">Dashboard</h1>

            <p class="dashboard-welcome">
                Welcome, <span class="dashboard-username">
                    <%= (username != null) ? username : "Guest"%>
                </span>!
            </p>

            <p class="dashboard-description">
                This is your dashboard page. Here you can manage Vouchers, Hot Deals, and Support Requests.
            </p>

            <%-- Navigation links --%>
            <nav class="dashboard-nav">
                <ul>
                    <li><a href="<%=request.getContextPath()%>/MainController?action=voucher">Manage Vouchers</a></li>
                    <li><a href="<%=request.getContextPath()%>/MainController?action=hotdeal">Manage Hot Deals</a></li>

                    <%-- ===================== SUPPORT REQUEST SECTION ===================== --%>
                    <% if ("CUSTOMER".equalsIgnoreCase(role)) {%>
                    <li><a href="<%=request.getContextPath()%>/jsp/createRequest.jsp">Create Support Request</a></li>
                    <li><a href="<%=request.getContextPath()%>/MainController?action=supportrequest">My Support Requests</a></li>
                        <% } else if ("STAFF".equalsIgnoreCase(role)) {%>
                    <li><a href="<%=request.getContextPath()%>/MainController?action=supportrequest">Assigned Support Requests</a></li>
                        <% } else if ("ADMIN".equalsIgnoreCase(role)) {%>
                    <li><a href="<%=request.getContextPath()%>/MainController?action=supportrequest">Manage All Support Requests</a></li>
                        <% } else { %>
                    <li><span style="color: gray;">(No Support Access)</span></li>
                        <% }%>

                    <%-- =============================================================== --%>

                    <li><a href="<%=request.getContextPath()%>/MainController?action=logout">Logout</a></li>
                </ul>
            </nav>
        </div>
    </body>
</html>
