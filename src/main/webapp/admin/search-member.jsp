
<%@ page import="com.gym.model.User" %>

<%
User member = (User) request.getAttribute("member");
String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Search Member</title>
    <link rel="stylesheet" href="/GymSlotManagement/css/search-member.css">
</head>
<body>

    <div class="container">

        <h2>Search Member</h2>

        <a href="/GymSlotManagement/admin/dashboard" class="back-button">
            Back to Dashboard
        </a>

        <form action="/GymSlotManagement/searchMember" method="post">

            <label>Search By</label>

            <select name="searchType" required>
                <option value="id">Member ID</option>
                <option value="email">Email</option>
            </select>

            <label>Enter Member ID or Email</label>

            <input type="text" name="searchValue"
                   placeholder="Enter ID or Email" required>

            <button type="submit">Search</button>

        </form>

        <% if (message != null) { %>
            <p class="message"><%=message%></p>
        <% } %>

        <% if (member != null) { %>

            <div class="result">

                <h3>Member Details</h3>

                <p><strong>Member ID:</strong> <%=member.getUserId()%></p>
                <p><strong>Name:</strong> <%=member.getName()%></p>
                <p><strong>Email:</strong> <%=member.getEmail()%></p>
                <p><strong>Role:</strong> <%=member.getRole()%></p>
                <p><strong>Created At:</strong> <%=member.getCreatedAt()%></p>

            </div>

        <% } %>

    </div>

</body>
</html>
