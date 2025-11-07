<%@page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.model.User" %>

<%
    User user = (User) session.getAttribute("user");
    List<String> allowedActions = (List<String>) session.getAttribute("allowedActions");

    if (user == null || !user.getRole().getRole().equalsIgnoreCase("admin")) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; margin-top: 50px; }
        a { display: block; margin: 15px; text-decoration: none; font-size: 18px; color: blue; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>

    <h2>Welcome  <%= user.getName() %>!</h2>

    <% if (allowedActions != null && allowedActions.contains("listRole")) { %>
        <a href="listRole">🔍 View Roles</a>
    <% } %>

    <% if (allowedActions != null && allowedActions.contains("listUser")) { %>
        <a href="listUser">👥 View Users</a>
    <% } %>

    <% if (allowedActions != null && allowedActions.contains("listPermission")) { %>
        <a href="listPermission">🔐 View Permissions</a>
    <% } %>

    <% if (allowedActions != null && allowedActions.contains("assignUserPermission")) { %>
        <a href="assignPermission.jsp">➕ Assign Permissions</a>
    <% } %>
    
     <% if (allowedActions != null && allowedActions.contains("addRole")) { %>
        <a href="addRole.jsp">➕ ADD ROLE</a>
    <% } %>
      <% if (allowedActions != null && allowedActions.contains("addUser")) { %>
        <a href="AddUser.jsp">➕ ADD User</a>
    <% } %>
     
         <a href="comboBox">🔐 Combo box</a>
    
      <% if (allowedActions != null && allowedActions.contains("addPermission")) { %>
        <a href="addPermission.jsp">➕ ADD Permission</a>
    <% } %>
    <a href="logout">🚪 Logout</a>


</body>
</html> 