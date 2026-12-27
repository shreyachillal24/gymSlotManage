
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
<title>Admin Dashboard | Gym Slot</title>

<link rel="stylesheet"
    href="/GymSlotManagement/css/admin-dashboard.css">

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

            <a href="/GymSlotManagement/viewMembers">
                View All Members
            </a>

            <a href="/GymSlotManagement/searchMember">
                Search Member
            </a>

            <a href="/GymSlotManagement/updateMember">
                Update Member
            </a>

            <a href="/GymSlotManagement/deleteMember">
                Delete Member
            </a>
            
            <a href="/GymSlotManagement/adminsignup">
    Register New Admin
</a>

        </div>

        <div class="logout">
            <a href="/GymSlotManagement/admin/logout">
                Logout
            </a>
        </div>

    </aside>

    <!-- Main Content -->

    <main class="main-content">

        <header class="topbar">

            <div>
                <h2>Admin Dashboard</h2>
                <p>Manage your gym members.</p>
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
                Manage member information and gym operations
                from one place.
            </p>

        </section>

        <section class="dashboard-content">

            <h2>Member Management</h2>

            <div class="card-container">

                <a href="/GymSlotManagement/viewMembers"
                   class="dashboard-card">

                    <h3>View All Members</h3>
                    <p>View the list of registered gym members.</p>

                </a>

                <a href="/GymSlotManagement/searchMember"
                   class="dashboard-card">

                    <h3>Search Member</h3>
                    <p>Find members using their ID or email.</p>

                </a>

                <a href="/GymSlotManagement/updateMember"
                   class="dashboard-card">

                    <h3>Update Member</h3>
                    <p>Update existing member information.</p>

                </a>

                <a href="/GymSlotManagement/deleteMember"
                   class="dashboard-card">

                    <h3>Delete Member</h3>
                    <p>Remove a member from the system.</p>

                </a>

            </div>

        </section>

    </main>

</div>

</body>
</html>
