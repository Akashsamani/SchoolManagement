<%@page import="java.io.PrintWriter"%>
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
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Role Management</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f4f6f8;
            margin: 0;
            padding: 0;
        }
        .container {
            width: 80%;
            margin: 30px auto;
            background: #fff;
            padding: 20px;
            border-radius: 12px;
            box-shadow: 0px 4px 12px rgba(0,0,0,0.1);
        }
        h2 {
            text-align: center;
            color: #333;
        }
        .actions {
            margin-bottom: 15px;
            text-align: right;
        }
        .btn {
            display: inline-block;
            padding: 8px 14px;
            margin: 3px;
            border-radius: 6px;
            text-decoration: none;
            font-size: 14px;
            font-weight: bold;
            transition: 0.3s;
        }
        .btn-add {
            background: #28a745;
            color: white;
        }
        .btn-add:hover {
            background: #218838;
        }
        .btn-back {
            background: #007bff;
            color: white;
        }
        .btn-back:hover {
            background: #0056b3;
        }
        .btn-delete {
            background: #dc3545;
            color: white;
        }
        .btn-delete:hover {
            background: #b02a37;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 12px;
        }
        th, td {
            padding: 10px;
            border: 1px solid #ddd;
            text-align: center;
        }
        th {
            background: #007bff;
            color: white;
        }
        tr:nth-child(even) {
            background: #f9f9f9;
        }
        .permissions {
            margin: 10px 0;
            font-size: 14px;
            color: #555;
        }
        .permissions span {
            display: inline-block;
            background: #e9ecef;
            padding: 4px 8px;
            border-radius: 5px;
            margin: 2px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h2>Role Management</h2>

        <%-- Show debug permissions --%>
        <div class="permissions">
            <%
                if (allowedActions != null) {
                    for (String s : allowedActions) {
            %>
                        <span><%= s %></span>
            <%
                    }
                } else {
            %>
                <span style="color: red;">⚠ No permissions assigned</span>
            <% } %>
        </div>

        <div class="actions">
            <% if (allowedActions != null && allowedActions.contains("addRole")) { %>
                <a href="addRole.jsp" class="btn btn-add">+ Add Role</a>
            <% } %>
            <a href="listUser" class="btn btn-back">⬅ Back</a>
        </div>

        <table>
            <thead>
                <tr>
                    <th>ID#</th>
                    <th>Role</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <s:iterator value="list">
                    <tr>
                        <td><s:property value="id"/></td>
                        <td><s:property value="role"/></td>
                        <td>
                            <% if (allowedActions != null && allowedActions.contains("deleteRole")) { %>
                                <a href="deleteRole?id=<s:property value='id'/>" class="btn btn-delete">Delete</a>
                            <% } %>
                        </td>
                    </tr>
                </s:iterator>
            </tbody>
        </table>
    </div>
</body>
</html>
