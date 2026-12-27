
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
if (session.getAttribute("resetEmail") == null ||
        session.getAttribute("resetRole") == null) {

    request.setAttribute("message",
            "Please enter your registered email first.");

    RequestDispatcher rd = request.getRequestDispatcher("/index.jsp");
    rd.forward(request, response);
    return;
}

String role = (String) session.getAttribute("resetRole");
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Reset Password | Gym Slot</title>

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

            <p class="small-heading">
                <%=role.equals("MEMBER") ? "MEMBER ACCOUNT" : "ADMINISTRATION"%>
            </p>

            <h1>Reset Password</h1>

            <p class="subtitle">
                Enter your new password below.
            </p>

            <% if(request.getAttribute("message") != null) { %>
                <p class="error-message">
                    <%=request.getAttribute("message")%>
                </p>
            <% } %>

            <form action="/GymSlotManagement/resetPassword"
                  method="post">

                <label>New Password</label>

                <input type="password"
                       name="password"
                       placeholder="Enter new password"
                       required>

                <label>Confirm Password</label>

                <input type="password"
                       name="confirmPassword"
                       placeholder="Confirm new password"
                       required>

                <button type="submit">Update Password</button>

            </form>

        </div>

    </div>

</div>

</body>
</html>
