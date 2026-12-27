
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Gym Slot Management System</title>

    <link rel="stylesheet" href="css/landing.css">
</head>

<body>

<div class="main-container">

    <div class="photo-panel">

        <img src="images/gym-interior.jpg" alt="Modern Gym Interior">

        <div class="photo-overlay">
            <div class="brand-content">

                <h1>Gym <span>Slot</span></h1>

                <h2>MANAGEMENT SYSTEM</h2>

                <div class="brand-line"></div>

            </div>
        </div>

    </div>

    <div class="selection-panel">

        <div class="welcome-content">

            <p class="small-heading">
                YOUR FITNESS, YOUR SCHEDULE
            </p>

            <h1>Welcome!</h1>

            <p class="description">
                Manage your gym schedule, reserve your workout
                slots and stay consistent.
            </p>

            <div class="section-heading">
                <span></span>
                <h2>How would you like to continue?</h2>
                <span></span>
            </div>

            <div class="role-card">

                <div class="role-icon">
                    M
                </div>

                <div class="role-details">
                    <h3>Member</h3>
                    <p>Book workout slots and manage your bookings.</p>
                </div>

                <a href="/GymSlotManagement/member/member-auth.jsp">
                    Continue <span>&rarr;</span>
                </a>

            </div>

            <div class="role-card">

                <div class="role-icon">
                    A
                </div>

                <div class="role-details">
                    <h3>Admin</h3>
                    <p>Manage members and oversee gym operations.</p>
                </div>

                <a href="/GymSlotManagement/admin/admin-auth.jsp">
                    Continue <span>&rarr;</span>
                </a>

            </div>

        </div>

    </div>

</div>

</body>
</html>
