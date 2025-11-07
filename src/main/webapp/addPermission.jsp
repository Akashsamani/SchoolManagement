<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags"%>
<%@ page import="com.model.User" %>
<% 
session = request.getSession();
User user=(User)session.getAttribute("user");
if (user == null) {
    response.sendRedirect("login.jsp");
  
}else{ %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add User</title>
</head>
<body>
<div align="center">

   
 <a href="listPermission">List Permission</a>

    <form action="addPermission" method="post">
        <table border="0">
            
            <tr>
                <td>Permission</td>
                <td><input type="text" name="permissionName" /></td>
            </tr>
          
            <tr>
                <td colspan="2" align="center">
                    <input type="submit" value="Submit" />
                </td>
            </tr>
        </table>
    </form>
</div>
<%} %>
</body>
</html>
