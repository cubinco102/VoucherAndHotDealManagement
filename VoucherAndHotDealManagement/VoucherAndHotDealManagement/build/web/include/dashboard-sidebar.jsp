<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="<%= request.getContextPath() %>/include/dashboard-sidebar.css">

<div class="dashboard-sidebar" id="dashboardSidebar">
    <button class="toggle-dashboard-btn" onclick="toggleDashboard()">
        <span class="arrow-icon">➜</span> <!-- Mặc định mũi tên chỉa ra -->
    </button>
    <h2>Dashboard</h2>
    <p>Welcome, ${loggedUser.name}!</p>

    <ul>
        <li><a href="<%=request.getContextPath()%>/MainController?action=voucher">Manage Vouchers</a></li>
        <li><a href="<%=request.getContextPath()%>/MainController?action=hotdeal">Manage Hot Deals</a></li>
        <li><a href="<%=request.getContextPath()%>/MainController?action=logout">Logout</a></li>
    </ul>
</div>

<script>
    function toggleDashboard() {
        var sidebar = document.getElementById("dashboardSidebar");
        var arrow = document.querySelector(".arrow-icon");

        if (sidebar.classList.contains("sidebar-open")) {
            sidebar.classList.remove("sidebar-open"); // Đóng sidebar
            arrow.style.transform = "rotate(0deg)"; // Mũi tên hướng ra ngoài
            arrow.innerHTML = "➜"; 
        } else {
            sidebar.classList.add("sidebar-open"); // Mở sidebar
            arrow.style.transform = "rotate(180deg)"; // Mũi tên quay vào trong
            arrow.innerHTML = "➜"; 
        }
    }
</script>
