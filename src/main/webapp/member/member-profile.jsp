
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.gym.model.User" %>

<%
User u = (User) session.getAttribute("user"); //MemberWebLoginServlet(user from)

if (u == null) {
    request.setAttribute("fail", "Please login first");
    request.getRequestDispatcher("member-login.jsp").forward(request, response);
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Profile | Gym Slot</title>

<link rel="stylesheet" href="/GymSlotManagement/css/member-profile.css">

</head>

<body>

    <div class="profile-container">

        <h1>My Profile</h1>
        <p class="subtitle">View your account information</p>

        <div class="profile-card">

            <div class="profile-icon">
                <%=u.getName().charAt(0)%>
            </div>

            <h2><%=u.getName()%></h2>
            <p class="role"><%=u.getRole()%></p>

            <div class="details">

                <div class="detail-row">
                    <span>User ID</span>
                    <strong><%=u.getUserId()%></strong>
                </div>

                <div class="detail-row">
                    <span>Name</span>
                    <strong><%=u.getName()%></strong>
                </div>

                <div class="detail-row">
                    <span>Email</span>
                    <strong><%=u.getEmail()%></strong>
                </div>

                <div class="detail-row">
                    <span>Role</span>
                    <strong><%=u.getRole()%></strong>
                </div>

                <div class="detail-row">
                    <span>Account Created</span>
                    <strong><%=u.getCreatedAt()%></strong>
                </div>

            </div>

            <a href="/GymSlotManagement/member/dashboard" class="back-button">Back to Dashboard</a>

        </div>

    </div>

</body>
</html>
