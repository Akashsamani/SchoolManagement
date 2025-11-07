<%@page import="com.daoimpl.UserPermissionDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.model.*" %>

<%
    session = request.getSession();
    User user = (User) session.getAttribute("user");

    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    UserPermissionDAO rolePermissionDAO = new UserPermissionDAO();
    List<Role> roles = rolePermissionDAO.getRole();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add User</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 0;
        }
        .container {
            width: 450px;
            margin: 60px auto;
            background: #fff;
            padding: 25px 30px;
            border-radius: 12px;
            box-shadow: 0px 4px 12px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            margin-bottom: 20px;
            color: #333;
        }
        .error {
            color: red;
            font-size: 14px;
            margin-bottom: 12px;
            text-align: center;
        }
        table {
            width: 100%;
        }
        td {
            padding: 10px 5px;
        }
        input[type="text"],
        input[type="email"],
        input[type="password"],
        select {
            width: 95%;
            padding: 8px;
            border: 1px solid #ccc;
            border-radius: 6px;
            font-size: 14px;
        }
        input[type="submit"] {
            background: #28a745;
            color: white;
            font-size: 15px;
            font-weight: bold;
            border: none;
            padding: 10px 20px;
            border-radius: 6px;
            cursor: pointer;
            transition: 0.3s;
        }
        input[type="submit"]:hover {
            background: #218838;
        }
        .btn-nav {
            display: inline-block;
            margin: 8px 5px;
            background: #007bff;
            color: white;
            padding: 8px 14px;
            border-radius: 6px;
            text-decoration: none;
            font-weight: bold;
            transition: 0.3s;
        }
        .btn-nav:hover {
            background: #0056b3;
        }
        .nav-links {
            text-align: center;
            margin-bottom: 15px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Add New User</h2>

        <% if (request.getAttribute("errorMessage") != null) { %>
            <div class="error"><%= request.getAttribute("errorMessage") %></div>
        <% } %>

        <div class="nav-links">
            <a href="listUser" class="btn-nav">⬅ Back</a>
            <a href="logout" class="btn-nav" style="background:#dc3545;">🚪 Logout</a>
        </div>

        <form action="addUser" method="post">
            <table>
                <tr>
                    <td>Name:</td>
                    <td><input type="text" name="name" required /></td>
                </tr>
                <tr>
                    <td>Last Name:</td>
                    <td><input type="text" name="last_name" required /></td>
                </tr>
                <tr>
                    <td>Number:</td>
                    <td><input type="text" name="number" required /></td>
                </tr>
                <tr>
                    <td>Email:</td>
                    <td><input type="email" name="email" required /></td>
                </tr>
                <tr>
                    <td>Password:</td>
                    <td><input type="password" name="password" required /></td>
                </tr>
                <tr>
                    <td>Role:</td>
                    <td>
                        <select name="roleId" required>
                            <option value="">-- Select Role --</option>
                            <% for (Role r : roles) { %>
                                <option value="<%= r.getId() %>"><%= r.getRole() %></option>
                            <% } %>
                        </select>
                    </td>
                </tr>
                <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Submit" />
                    </td>
                </tr>
            </table>
        </form>
    </div>
</body>
</html>
