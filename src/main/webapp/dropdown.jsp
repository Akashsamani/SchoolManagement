<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="s" uri="/struts-tags" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Form</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- jQuery -->
    <script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>

    <!-- Bootstrap JS (Optional for interactivity) -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

    <style>
        body {
            background-color: #f8f9fa;
        }
        .form-container {
            margin-top: 50px;
        }
    </style>
</head>
<body>

<div class="container form-container">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card shadow-lg">
                <div class="card-header text-center bg-primary text-white">
                    <h4>User Form</h4>
                </div>

                <div class="card-body">
                    <form action="#" method="post">

                    
                        <div class="mb-3">
                            <label for="id" class="form-label">ID:</label>
                            <input type="text" id="id" name="id" class="form-control">
                        </div>

                   
                        <div class="mb-3">
                            <label for="name" class="form-label">Name:</label>
                            <input type="text" id="name" name="name" class="form-control">
                        </div>

                      
                        <div class="mb-3">
                            <label for="countryId" class="form-label">Country:</label>
                            <select name="countryId" id="countryId" class="form-select" onchange="fetchProvinces(this.value)">
                                <option value="">-- Select Country --</option>
                                <s:iterator value="countries">
                                    <option value="<s:property value='id'/>">
                                        <s:property value="name"/>
                                    </option>
                                </s:iterator>
                            </select>
                        </div>

                        <!-- Province -->
                        <div class="mb-3">
                            <label for="provinceCombo" class="form-label">Province:</label>
                            <select id="provinceCombo" name="selectedProvince" class="form-select">
                                <option value="">Select Province</option>
                            </select>
                        </div>

                        <!-- Gender -->
                        <div class="mb-3">
                            <label class="form-label">Gender:</label><br>
                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio" name="gender" id="male" value="Male">
                                <label class="form-check-label" for="male">Male</label>
                            </div>
                            <div class="form-check form-check-inline">
                                <input class="form-check-input" type="radio" name="gender" id="female" value="Female">
                                <label class="form-check-label" for="female">Female</label>
                            </div>
                        </div>

                        <!-- Submit -->
                        <div class="d-grid">
                            <button type="submit" class="btn btn-success">Submit</button>
                        </div>

                    </form>
                </div>
            </div>

        </div>
    </div>
</div>

<!-- AJAX Script -->
<script>
function fetchProvinces(countryId) {
    if (!countryId) return;

    $.ajax({
        url: "getProvinces",
        type: "GET",
        data: { countryId: countryId },
        success: function(data) {
            var provinceCombo = $('#provinceCombo');
            provinceCombo.empty().append('<option value="">Select Province</option>');
            data.forEach(function(province) {
                provinceCombo.append(
                    $('<option>', {
                        value: province.id,
                        text: province.name
                    })
                );
            });
        },
        error: function() {
            alert("Error fetching provinces.");
        }
    });
}
</script>

</body>
</html>
