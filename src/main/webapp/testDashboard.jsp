<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    List<String> allowedActions = (List<String>) session.getAttribute("allowedActions");

    if (user == null || !user.getRole().getRole().equalsIgnoreCase("test")) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <!-- Bootstrap CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f4f6f9;
            font-family: 'Segoe UI', sans-serif;
        }
        .card-box {
            transition: 0.3s ease;
            border: none;
            border-radius: 12px;
            background-color: #ffffff;
        }
        .card-box:hover {
            transform: translateY(-6px);
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
        }
        .card-box h5 {
            margin: 0;
            font-weight: 500;
        }
        .logout-btn {
            font-weight: bold;
            background-color: #dc3545;
            color: white;
            border: none;
            border-radius: 12px;
        }
        .logout-btn:hover {
            background-color: #c82333;
        }
    </style>
</head>
<body>

<div class="container mt-5">
    <div class="text-center mb-4">
        <h2>👋 Welcome, <%= user.getName() %>!</h2>
        <p class="text-muted">TEST Dashboard</p>
    </div>

    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4">
        <% if (allowedActions.contains("listRole")) { %>
            <div class="col">
                <a href="listRole" class="text-decoration-none text-dark">
                    <div class="card card-box p-4 text-center shadow-sm">
                        <h5>🔍 View Roles</h5>
                    </div>
                </a>
            </div>
        <% } %>

        <% if (allowedActions.contains("listUser")) { %>
            <div class="col">
                <a href="listUser" class="text-decoration-none text-dark">
                    <div class="card card-box p-4 text-center shadow-sm">
                        <h5>👥 View Users</h5>
                    </div>
                </a>
            </div>
        <% } %>

        <% if (allowedActions.contains("listPermission")) { %>
            <div class="col">
                <a href="listPermission" class="text-decoration-none text-dark">
                    <div class="card card-box p-4 text-center shadow-sm">
                        <h5>🔐 View Permissions</h5>
                    </div>
                </a>
            </div>
        <% } %>

        <% if (allowedActions.contains("assignUserPermission")) { %>
            <div class="col">
                <a href="assignPermission.jsp" class="text-decoration-none text-dark">
                    <div class="card card-box p-4 text-center shadow-sm">
                        <h5>📋 Assign Permissions</h5>
                    </div>
                </a>
            </div>
        <% } %>

        <% if (allowedActions.contains("addRole")) { %>
            <div class="col">
                <a href="addRole.jsp" class="text-decoration-none text-dark">
                    <div class="card card-box p-4 text-center shadow-sm">
                        <h5>➕ Add Role</h5>
                    </div>
                </a>
            </div>
        <% } %>

        <% if (allowedActions.contains("addUser")) { %>
            <div class="col">
                <a href="AddUser.jsp" class="text-decoration-none text-dark">
                    <div class="card card-box p-4 text-center shadow-sm">
                        <h5>👤 Add User</h5>
                    </div>
                </a>
            </div>
        <% } %>

        <% if (allowedActions.contains("addPermission")) { %>
            <div class="col">
                <a href="addPermission.jsp" class="text-decoration-none text-dark">
                    <div class="card card-box p-4 text-center shadow-sm">
                        <h5>🔧 Add Permission</h5>
                    </div>
                </a>
            </div>
        <% } %>

        <div class="col">
            <form action="logout" method="post">
                <button type="submit" class="btn logout-btn w-100 py-3 mt-2">🚪 Logout</button>
            </form>
        </div>
    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
