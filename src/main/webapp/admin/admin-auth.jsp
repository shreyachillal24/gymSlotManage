
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Login | Gym Slot</title>

    <link rel="stylesheet" href="/GymSlotManagement/css/auth.css">
</head>

<body>

<div class="auth-container">

    <!-- LEFT PHOTO SECTION -->
    <div class="auth-photo">

        <img src="/GymSlotManagement/images/gym-interior.jpg"
             alt="Modern Gym Interior">

        <div class="photo-content">

            <h1>Gym <span>Slot</span></h1>

            <p>MANAGEMENT SYSTEM</p>

            <div class="photo-line"></div>

            <h2>Your fitness, your schedule.</h2>

        </div>

    </div>

    <!-- RIGHT LOGIN SECTION -->
    <div class="auth-content">

        <div class="auth-form">

            <p class="small-heading">ADMINISTRATION</p>

            <h1>Welcome Back!</h1>

            <p class="subtitle">
                Login to manage gym operations.
            </p>

            <% if(request.getAttribute("fail") != null) { %>

                <p class="error-message">
                    <%=request.getAttribute("fail")%>
                </p>

            <% } %>

            <form action="/GymSlotManagement/adminlogin"
                  method="post">

                <label>Email Address</label>

                <input type="email"
                       name="email"
                       placeholder="Enter your email"
                       required>

                <label>Password</label>

                <input type="password"
                       name="password"
                       placeholder="Enter your password"
                       required>

                <div class="forgot-row">

                    <a href="/GymSlotManagement/admin/forgot-password.jsp">
                        Forgot Password?
                    </a>

                </div>

                <button type="submit">Login</button>

            </form>

            <p class="bottom-text">
                Gym Slot Management System
            </p>

        </div>

    </div>

</div>

</body>
</html>
