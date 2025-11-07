<%@page import="com.daoimpl.UserPermissionDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*" %>
<%@ page import="com.model.*" %>
<%@ page import="com.daoimpl.UserDaoimpl" %>

<%

    User user = (User) session.getAttribute("user");
    List<String> allowedActions = (List<String>) session.getAttribute("allowedActions");

    if (user == null || allowedActions == null || !allowedActions.contains("assignUserPermission")) {
        response.sendRedirect("login.jsp"); // 🔒 Redirect if not allowed
        return;
    }

    // Load user list
    UserDaoimpl userDao = new UserDaoimpl();
    List<User> users = userDao.users();

    // Load permission list
    UserPermissionDAO permissionDAO = new UserPermissionDAO();
    List<Permission> permissions = permissionDAO.getAllPermissions();
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Assign Permission to User</title>
</head>
<body>
    <div align="center">
        <h2>Assign Permissions to a User</h2>
        <form action="assignUserPermission" method="post">
            <table border="0">
                <tr>
                    <td>Select User:</td>
                    <td>
                        <select name="userId" required>
                            <option value="">-- Select User --</option>
                            <% for (User u : users) { %>
                                <option value="<%= u.getId() %>">
                                    <%= u.getEmail() %>
                                </option>
                            <% } %>
                        </select>
                    </td>
                </tr>

                <tr>
                    <td>Select Permissions:</td>
                    <td>
                        <% for (Permission p : permissions) { %>
                            <label>
                                <input type="checkbox" name="permissionIds" value="<%= p.getId() %>" />
                                <%= p.getPermission() %>
                            </label><br>
                        <% } %>
                    </td>
                </tr>

                <tr>
                    <td colspan="2" align="center">
                        <input type="submit" value="Assign Permissions" />
                    </td>
                </tr>
            </table>
        </form>
    </div>
</body>
</html>
