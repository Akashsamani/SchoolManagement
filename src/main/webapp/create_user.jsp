<%@ taglib prefix="s" uri="/struts-tags" %>
<html>
<head>
    <title>User Registration</title>
</head>
<body>
    <h2>User Registration</h2>

    <s:form action="registerUser" method="post">
        <s:textfield name="name" label="Name" required="true"/>
        <s:textfield name="last_name" label="LastName" required="true"/>
        <s:textfield name="number" label="Number" required="true"/>
        <s:textfield name="email" label="Email" required="true"/>
        <s:password name="password1" label="Password" required="true"/>
        <s:submit value="Register"/>
    </s:form>
</body>
</html>
