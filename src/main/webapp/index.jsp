<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home Page</title>

    <!-- Bootstrap 5 CDN -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: #f4f6f9;
        }
        .navbar {
            border-radius: 0 0 12px 12px;
        }
        .dashboard-card {
            border-radius: 16px;
            transition: all 0.3s ease-in-out;
        }
        .dashboard-card:hover {
            transform: translateY(-6px);
            box-shadow: 0px 8px 20px rgba(0,0,0,0.1);
        }
        .dashboard-icon {
            font-size: 2.5rem;
            margin-bottom: 10px;
        }
    </style>
</head>
<body>

    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-primary shadow-sm">
        <div class="container">
            <a class="navbar-brand fw-bold" href="#">🏠 MyApp Dashboard</a>
        </div>
    </nav>

    <!-- Main Content -->
    <div class="container py-5">
        <div class="text-center mb-5">
            <h2 class="fw-bold">Welcome to the Dashboard</h2>
            <p class="text-muted">Manage Users, Roles, and Permissions efficiently</p>
        </div>

        <div class="row g-4">
            <!-- User Management -->
            <div class="col-md-4">
                <div class="card dashboard-card text-center shadow-sm p-4">
                    <div class="dashboard-icon text-primary">👥</div>
                    <a href="userReport.action">Download User Report (PDF)</a>

                    <h5 class="fw-bold mb-3">User Management</h5>
                  <!--  <a href="listUser" class="btn btn-outline-primary w-100 mb-2">View Users</a> -->
                   <!-- <a href="register" class="btn btn-outline-success w-100 mb-2">Register User</a> -->

                     <a href="create_user.jsp" class="btn btn-outline-success w-100 mb-2">Register New User</a>
                    <a href="getUser.jsp" class="btn btn-outline-warning w-100 mb-2">Search User</a>
                    <a href="loginPage" class="btn btn-outline-secondary w-100">Login</a>
                </div>
            </div>

            <!-- Role Management -->
            <div class="col-md-4">
                <div class="card dashboard-card text-center shadow-sm p-4">
                    <div class="dashboard-icon text-dark">🛡️</div>
                    <h5 class="fw-bold mb-3">Role Management</h5>
                    <a href="addRole.jsp" class="btn btn-outline-dark w-100 mb-2">Add Role</a>
                    <a href="listRole" class="btn btn-outline-dark w-100">List Roles</a>
                    <form action="backupDatabaseAction" method="post" class="mt-3">
                        <input type="submit" value="Backup Database" class="btn btn-outline-dark w-100" />
                    </form>
                </div>
            </div>

            <!-- Permission Management -->
            <div class="col-md-4">
                <div class="card dashboard-card text-center shadow-sm p-4">
                    <div class="dashboard-icon text-info">⚙️</div>
                    <h5 class="fw-bold mb-3">Permission Management</h5>
                    <a href="addPermission.jsp" class="btn btn-outline-info w-100 mb-2">Add Permission</a>
                    <a href="listPermission" class="btn btn-outline-info w-100 mb-2">List Permissions</a>
                    <a href="assignPermission.jsp" class="btn btn-outline-warning w-100">Assign Permissions</a>
                </div>
            </div>
        </div>

        <!-- Others -->
        <div class="row g-4 mt-4">
            <div class="col-md-4 offset-md-4">
                <div class="card dashboard-card text-center shadow-sm p-4">
                    <div class="dashboard-icon text-primary">📦</div>
                    <h5 class="fw-bold mb-3">Other Tools</h5>
                    <a href="comboBox" class="btn btn-outline-primary w-100">ComboBox</a>
                </div>
            </div>
        </div>

    </div>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
