
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Forgot Password | Member</title>

    <link rel="stylesheet" href="/GymSlotManagement/css/auth.css">
</head>
<body>

<div class="auth-container">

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

    <div class="auth-content">

        <div class="auth-form">

            <p class="small-heading">MEMBER ACCOUNT</p>

            <h1>Forgot Password?</h1>

            <p class="subtitle">
                Enter your registered email to reset your password.
            </p>

            <% if(request.getAttribute("message") != null) { %>
                <p class="error-message">
                    <%=request.getAttribute("message")%>
                </p>
            <% } %>

            <form action="/GymSlotManagement/forgotPassword"
                  method="post">

                <input type="hidden" name="role" value="MEMBER">

                <label>Email Address</label>

                <input type="email"
                       name="email"
                       placeholder="Enter your registered email"
                       required>

                <button type="submit">Continue</button>

            </form>

            <p class="bottom-text">
                <a href="/GymSlotManagement/member/member-auth.jsp">
                    Back to Login
                </a>
            </p>

        </div>

    </div>

</div>

</body>
</html>
