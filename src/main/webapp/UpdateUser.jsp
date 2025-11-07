<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ taglib prefix="s" uri="/struts-tags" %>
        <%@ page import="java.util.*" %>
<%@ page import="com.model.*" %>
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
<title>Edit User</title>
</head>
<body>
<div align="center">

<a href="listUser">BACK</a><br>
<a href="logout">LOG OUT</a>
  <form action="editUser" method="post">
        <table border="0" >
         <tr>
              
               
                <td><input type="text" id="id" name="id" hidden="" value="<s:property value='user.id'/>"></td>
            </tr>
           <tr>
              
                <td><label for="name">Name:</label></td>
                <td><input type="text" id="name" name="name"  value="<s:property value='user.name'/>"></td>
            </tr>
            <tr>
                <td><label for="last_name">Last Name:</label></td>
                <td><input type="text" id="last_name" name="last_name" value="<s:property value='user.last_name'/>"></td>
            </tr>
             <tr>
                <td><label for="number">Number:</label></td>
                <td><input type="text" id="number" name="number" value="<s:property value='user.number'/>" /></td>
            </tr>
            <tr>
                <td><label for="email">Email:</label></td>
                <td><input type="text" id="email" name="email" value='<s:property value='user.email'/>' /></td>
            </tr>
            <tr>
                <td><label for="password">Password:</label></td>
                <td><input type="password" id="password" name="password" value="<s:property value='user.password'/>"/></td>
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