
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Member Account | Gym Slot</title>

    <link rel="stylesheet" href="/GymSlotManagement/css/member-auth.css">
</head>
<body>

<div class="auth-container" id="authContainer"
     data-login-failed="<%= request.getAttribute("fail") != null %>"
     data-signup-failed="<%= request.getAttribute("signupFail") != null %>">
     
    <!-- LOGIN FORM -->
    <div class="form-container login-container">

        <form action="/GymSlotManagement/memberlogin" method="post">

            <p class="small-heading">MEMBER ACCOUNT</p>
            <h1>Welcome Back!</h1>
            <p class="subtitle">Login to continue your fitness journey.</p>

            <% if(request.getAttribute("fail") != null) { %>
                <p class="message error">
                    <%=request.getAttribute("fail")%>
                </p>
            <% } %>

            <% if(request.getAttribute("signupSuccess") != null) { %>
                <p class="message success">
                    <%=request.getAttribute("signupSuccess")%>
                </p>
            <% } %>

            <label>Email Address</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>

            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Enter your password" required>

            <div class="forgot-row">
                <a href="/GymSlotManagement/member/forgot-password.jsp">
                    Forgot Password?
                </a>
            </div>

            <button type="submit">Login</button>

            <p class="mobile-switch">
                Don't have an account?
                <a href="#" id="mobileSignup">Sign Up</a>
            </p>
            
          
            

        </form>

    </div>

    <!-- SIGNUP FORM -->
    <div class="form-container signup-container">

        <form action="/GymSlotManagement/membersignup" method="post">

            <p class="small-heading">NEW MEMBER</p>
            <h1>Create Account</h1>
            <p class="subtitle">Join us and book your workout slots.</p>

            <% if(request.getAttribute("signupFail") != null) { %>
                <p class="message error">
                    <%=request.getAttribute("signupFail")%>
                </p>
            <% } %>

            <label>Full Name</label>
            <input type="text" name="name"
                   placeholder="Enter your name" required>

            <label>Email Address</label>
            <input type="email" name="email"
                   placeholder="Enter your email" required>

            <label>Password</label>
            <input type="password" name="password"
                   placeholder="Create a password" required>

            <button type="submit">Sign Up</button>

            <p class="mobile-switch">
                Already have an account?
                <a href="#" id="mobileLogin">Login</a>
            </p>
      

        </form>

    </div>

    <!-- SLIDING PANEL -->
    <div class="overlay-container">

        <div class="overlay">

            <div class="overlay-panel overlay-left">

                <h1>Welcome Back!</h1>

                <p>
                    Already a member? Login and continue
                    managing your gym bookings.
                </p>

                <button class="outline-button" id="showLogin"
                        type="button">
                    Login
                </button>

            </div>

            <div class="overlay-panel overlay-right">

                <h1>Hello, Friend!</h1>

                <p>
                    New to our gym? Create an account and
                    start booking your workout slots.
                </p>

                <button class="outline-button" id="showSignup"
                        type="button">
                    Sign Up
                </button>

            </div>

        </div>

    </div>

</div>

<script src="/GymSlotManagement/js/member-auth.js"></script>

</body>
</html>
