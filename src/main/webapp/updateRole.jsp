<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <title>Update Role</title>
</head>
<body>

<div align="center">
  <h2>Update Role</h2>
  <a href="listRole">🔙 Back to Role List</a>
  <br/><br/>

  <form action="editRole" method="post">
    <!-- Using HTML table for form -->
    <table border="1" cellpadding="10">
      <!-- Hidden field for role ID -->
      <tr >
        <td>ID:</td>
        <td>
          <input type=text name="id" value="<s:property value='role.id'/>"/>
        </td>
      </tr>

      <!-- Role name input -->
      <tr>
        <td>Role Name:</td>
        <td>
            <input type=text name="id" value="<s:property value='role.role'/>"/>
        </td>
      </tr>

      <!-- Submit button -->
      <tr>
        <td colspan="2" align="center">
          <button type="submit">✅ Update Role</button>
        </td>
      </tr>
    </table>
  </form>
</div>

</body>
</html>
