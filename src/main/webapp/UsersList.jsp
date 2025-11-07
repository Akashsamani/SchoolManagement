<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ page import="java.util.*" %>
<%@ page import="com.model.*" %>

<%
    session = request.getSession();
    User user = (User) session.getAttribute("user");
    List<String> allowedActions = (List<String>) session.getAttribute("allowedActions");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    String role = user.getRole().getRole().toLowerCase();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<div class="container mt-4">

    <!-- Dashboard button -->
    <div class="mb-3">
        <% if ("admin".equals(role)) { %>
            <a href="adminDashboard.jsp" class="btn btn-sm btn-primary">Go to Admin Dashboard</a>
        <% } else if ("test".equals(role)) { %>
            <a href="testDashboard.jsp" class="btn btn-sm btn-secondary">Go to Test Dashboard</a>
        <% } else if ("user".equals(role)) { %>
            <a href="userDashboard.jsp" class="btn btn-sm btn-info">Go to User Dashboard</a>
        <% } %>
    </div>

    <!-- Top links -->
    <div class="mb-3">

        <% if (allowedActions.contains("addUser")) { %>
            <a href="AddUser.jsp" class="btn btn-sm btn-success">+ Add User</a>
        <% } %>

    </div>

    <h5>Welcome, <s:property value="#session.user.name" /></h5>

    <!-- User Table -->
    <table class="table table-bordered table-sm">
        <thead class="table-light">
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Last</th>
                <th>Number</th>
                <th>Email</th>
                <th>Password</th>
                <th>Actions</th>
            </tr>
        </thead>
        <tbody>
            <s:iterator value="users">
                <tr>
                    <td><s:property value="id" /></td>
                    <td><s:property value="name" /></td>
                    <td><s:property value="last_name" /></td>
                    <td><s:property value="number" /></td>
                    <td><s:property value="email" /></td>
                    <td><s:property value="password" /></td>
                    <td>
                        <% if (allowedActions.contains("updateUser")) { %>
                            <a href="updateUser?id=<s:property value='id' />" class="btn btn-sm btn-warning">Edit</a>
                        <% } %>
                        <% if (allowedActions.contains("deleteUser")) { %>
                            <a href="deleteUser?id=<s:property value='id' />" class="btn btn-sm btn-danger">Delete</a>
                        <% } %>
                    </td>
                </tr>
            </s:iterator>
        </tbody>
    </table>
</div>

</body>
</html>
