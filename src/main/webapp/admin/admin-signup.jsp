
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Admin Signup | Gym Slot</title>

    <link rel="stylesheet"
          href="/GymSlotManagement/css/auth.css">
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
            <h2>Administrator Registration</h2>
        </div>
    </div>

    <div class="auth-content">

        <div class="auth-form">

            <p class="small-heading">ADMINISTRATION</p>

            <h1>Create Account</h1>

            <p class="subtitle">
                Register a new administrator account.
            </p>

            <% if(request.getAttribute("signupSuccess") != null) { %>
                <p class="message success">
                    <%=request.getAttribute("signupSuccess")%>
                </p>
            <% } %>

            <% if(request.getAttribute("signupFail") != null) { %>
                <p class="message error">
                    <%=request.getAttribute("signupFail")%>
                </p>
            <% } %>

            <form action="/GymSlotManagement/adminsignup"
                  method="post">

                <label>Full Name</label>

                <input type="text" name="name"
                       placeholder="Enter your name" required>

                <label>Email Address</label>

                <input type="email" name="email"
                       placeholder="Enter your email" required>

                <label>Password</label>

                <input type="password" name="password"
                       placeholder="Create a password" required>

                <button type="submit">Create Admin Account</button>

            </form>

        </div>

    </div>

</div>

</body>
</html>
