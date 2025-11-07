<%@ taglib uri="/struts-tags" prefix="s" %>
<html>
<head><title>Verify Code</title></head>
<body>
    <h2>Enter Verification Code</h2>
    <s:form action="verifyCode">
        <s:textfield name="inputCode" label="Enter Code" />
        <s:submit value="Verify" />
    </s:form>
</body>
</html>
