<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Backup Successful</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background-color: #f8f9fa;
        }
        .card {
            max-width: 400px;
            margin: 120px auto;
            text-align: center;
            border: none;
            border-radius: 15px;
            box-shadow: 0 5px 15px rgba(0,0,0,0.1);
            padding: 25px;
        }
        .icon {
            font-size: 40px;
            color: #28a745;
        }
    </style>
</head>
<body>

<div class="card">
    <div class="icon mb-2">✅</div>
    <h5 class="fw-bold mb-2">Backup Successful!</h5>
    <p class="text-muted mb-3">Database backup has been created successfully.</p>
    <a href="index.jsp" class="btn btn-dark btn-sm px-4">Go Back</a>
</div>

</body>
</html>
