<%@page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="<%= request.getContextPath() %>/css/login.css">
    

</head>
<body class="login-page">
    
    <jsp:include page="/include/background.jsp"/>

    <div class="login-container">
        <h1 class="login-title">Login</h1>

        <%-- Hiển thị thông báo lỗi nếu có --%>
        <% 
            String errorMessage = (String) request.getAttribute("errorMessage");
            if (errorMessage != null) { 
        %>
            <div class="login-error"><%= errorMessage %></div>
        <% 
            } 
        %>

        <form action="<%=request.getContextPath()%>/MainController" method="post">
            <%-- Ẩn action "login" để MainController chuyển tiếp đến LoginController --%>
            <input type="hidden" name="action" value="login">
            
            <label style="color: white" for="username">Username:</label>
            <input type="text" id="username" name="username" class="login-input" required>
            <br><br>
            
            <label style="color: white" for="password">Password:</label>
            <input type="password" id="password" name="password" class="login-input" required>
            <br><br>
            
            <input type="submit" value="Login" class="login-button">
            
        </form>
    </div>
                 
    
</body>
</html>
