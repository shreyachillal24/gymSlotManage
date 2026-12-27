
<%@ page import="com.gym.model.User" %>

<%
User member = (User) request.getAttribute("member");
String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Update Member</title>
    <link rel="stylesheet" href="/GymSlotManagement/css/update-member.css">
</head>
<body>

    <div class="container">

        <h2>Update Member Details</h2>

        <a href="/GymSlotManagement/admin/dashboard" class="back-button">
            Back to Dashboard
        </a>

        <!-- Search Member -->
        <form action="/GymSlotManagement/updateMember" method="post">

            <input type="hidden" name="action" value="search">

            <label>Enter Member ID</label>

            <input type="number" name="userId"
                   placeholder="Enter Member ID" required>

            <button type="submit">Search Member</button>

        </form>

        <% if (message != null) { %>
            <p class="message"><%=message%></p>
        <% } %>

        <!-- Display Member Details -->
        <% if (member != null) { %>

            <div class="result">

                <h3>Member Details</h3>

                <form action="/GymSlotManagement/updateMember" method="post">

                    <input type="hidden" name="action" value="update">

                    <input type="hidden" name="userId"
                           value="<%=member.getUserId()%>">

                  <!-- <label>Member ID</label>-->  
                    <input type="hidden" name="userId"
                           value="<%=member.getUserId()%>" readonly>

                    <label>Name</label>
                    <input type="text" name="name"
                           value="<%=member.getName()%>" required>

                    <label>Email</label>
                    <input type="email" name="email"
                           value="<%=member.getEmail()%>" required>

                    <button type="submit">Update Member</button>

                </form>

            </div>

        <% } %>

    </div>

</body>
</html>
