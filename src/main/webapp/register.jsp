<%@ taglib uri="/struts-tags" prefix="s" %>
<html>
<head><title>Register</title></head>
<body>
  <!DOCTYPE html>
  <html>
  <head>
      <title>User Registration</title>
  </head>
  <body>
      <h2>User Registration with Email Verification</h2>

     <s:form action="checkUser" method="post">
         <s:textfield name="name" label="Name" required="true"/>
         <s:textfield name="email" label="Email" required="true"/>
         <s:password name="password1" label="Password" required="true"/>
         <s:submit value="Register"/>
     </s:form>


  </body>
  </html>

</body>
</html>



