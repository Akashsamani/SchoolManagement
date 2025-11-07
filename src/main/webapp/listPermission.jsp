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
    <title>Role List</title>
</head>
<body>
   <%
        if (allowedActions != null && allowedActions.contains("addPermission")) {
    %>
        <a href="addPermission.jsp">+ ADD Permission</a>
    <%
        }
    %>
<div align="center">
    <a href=listUser>Back</a>
    <table border="1">
        <thead>
            <tr>
                <th>ID#</th>
                <th>Permission</th>
                   <th>Action</th>
               
            </tr>
        </thead>
        <tbody>
        <s:iterator value="permissions">
            <tr>
                <td><s:property value="id"/></td>
                <td><s:property value="permission"/></td>
               
                <td>
                
                
                    <%
                        if (allowedActions != null && allowedActions.contains("deletPermission")) {
                    %>
                       <a href="deletePermission?id=<s:property value='id'/>">Delete</a>
                    <%
                        }
                    %>
     <!--        <a href="updateRole?id=<s:property value='id'/>">Edit</a>      -->   
            
                   
                </td>
            </tr>
        </s:iterator>
        </tbody>
    </table>
</div>
</body>
</html>
