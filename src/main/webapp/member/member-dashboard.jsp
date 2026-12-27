<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.gym.model.User" %>

<%
User u = (User) session.getAttribute("user");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Member Dashboard | Gym Slot</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/member-dashboard.css">
</head>

<body>

    <div class="dashboard">

        <!-- Sidebar -->
        <aside class="sidebar">

            <div class="logo">
                <h2>GYM<span>SLOT</span></h2>
                <p>Management System</p>
            </div>

            <div class="menu">
                <p class="menu-heading">MENU</p>

                <a href="#" class="active">Dashboard</a>
                <a href="/GymSlotManagement/memberprofile">My Profile</a>
                <a href="/GymSlotManagement/availableSeats">Available Seats</a>
                <a href="/GymSlotManagement/bookSlot">Book Gym Slot</a>
                <a href="/GymSlotManagement/myBookings">View My Bookings</a>
                <a href="/GymSlotManagement/cancelBooking">Cancel Booking</a>
            </div>

            <div class="logout">
                <a href="/GymSlotManagement/member/logout">Logout</a>
            </div>

        </aside>
        
        <%
String message = (String) request.getAttribute("message");

if (message != null) {
%>
    <p class="success-message"><%=message%></p>
<%
}
%>

        <!-- Main Content -->
        <main class="main-content">

            <header class="topbar">
                <div>
                    <h2>Member Dashboard</h2>
                    <p>Welcome to your gym space.</p>
                </div>

               <div class="profile">
    				<div class="profile-icon">
        <%=u.getName().charAt(0)%>
    </div>

    <span><%=u.getName()%></span>
</div>
            </header>

            <section class="welcome-section">
                <h1>Welcome Back, <%=u.getName()%>!</h1>
                <p>
                    Manage your gym sessions and reservations
                    from one place.
                </p>
            </section>

            <section class="dashboard-content">

                <h2>What would you like to do?</h2>

                
<div class="card-container">

    <a href="/GymSlotManagement/memberprofile" class="dashboard-card">
        <h3>My Profile</h3>
        <p>View your personal information.</p>
    </a>

    <a href="/GymSlotManagement/availableSeats" class="dashboard-card">
        <h3>Available Seats</h3>
        <p>Check available gym seats.</p>
    </a>

    <a href="/GymSlotManagement/bookSlot" class="dashboard-card">
        <h3>Book Gym Slot</h3>
        <p>Reserve a seat for your workout.</p>
    </a>

    <a href="/GymSlotManagement/myBookings" class="dashboard-card">
        <h3>My Bookings</h3>
        <p>View your current bookings.</p>
    </a>

   <a href="/GymSlotManagement/cancelBooking" class="dashboard-card">
    <h3>Cancel Booking</h3>
    <p>Cancel an existing reservation.</p>
</a>
</div>
                

            </section>

        </main>

    </div>

</body>
</html>
