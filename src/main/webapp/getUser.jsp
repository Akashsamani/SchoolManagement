<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <title>Fetch User</title>

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: #f4f6f9;
        }
        .card {
            border-radius: 16px;
            box-shadow: 0px 6px 16px rgba(0,0,0,0.1);
        }
        .result-box {
            background: #f9f9f9;
            border-radius: 12px;
            padding: 15px;
            margin-top: 20px;
        }
    </style>
</head>
<body>

    <div class="container d-flex justify-content-center align-items-center vh-100">
        <div class="card p-4 w-100" style="max-width: 500px;">
            <h2 class="text-center text-primary mb-4">🔎 Fetch User by ID</h2>

            <!-- Struts2 Form -->
            <s:form action="getUser" theme="simple">
                <div class="mb-3">
                    <label class="form-label">Enter User ID</label>
                    <s:textfield name="id" cssClass="form-control" placeholder="Enter user ID" />
                </div>
                <div class="d-grid">
                    <s:submit cssClass="btn btn-primary" value="Fetch User" />
                </div>
            </s:form>

            <!-- Display Result -->
            <s:if test="user != null">
                <div class="result-box mt-4">
                    <h5 class="text-success">✅ User Found</h5>
                    <p><strong>Name:</strong> <s:property value="user.name" /></p>
                    <p><strong>Email:</strong> <s:property value="user.email" /></p>
                    <p><strong>Data Source:</strong> <s:property value="source" /></p>
                </div>
            </s:if>

            <s:else>
                <div class="mt-3 text-center text-muted">
                    <em>No user fetched yet.</em>
                </div>
            </s:else>
        </div>
    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
