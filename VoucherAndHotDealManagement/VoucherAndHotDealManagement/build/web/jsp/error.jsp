<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Error Page</title>
        <link rel="stylesheet" type="text/css" href="../css/file.css">
    </head>
    <body>
        <h1>Error Occurred</h1>

        <p>
            <%
                // Lấy thông báo lỗi từ request
                String errorMessage = (String) request.getAttribute("errorMessage");
                if (errorMessage != null && !errorMessage.trim().isEmpty()) {
            %>
            <strong>Error Details:</strong> <%= errorMessage%>
            <%
            } else {
            %>
            Sorry, something went wrong. Please try again later.
            <%
                }
            %>
        </p>

        <!-- Link to return to the Home page -->
        <a href="<%= request.getContextPath()%>/MainController?action=dashboard">Return to Home</a>
    </body>
</html>
