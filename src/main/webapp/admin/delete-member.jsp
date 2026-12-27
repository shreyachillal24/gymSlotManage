
<!DOCTYPE html>
<html>
<head>
    <title>Delete Member</title>
    <link rel="stylesheet" href="/GymSlotManagement/css/delete-member.css">
</head>
<body>

    <div class="container">

        <h2>Delete Member</h2>

        <a href="/GymSlotManagement/admin/dashboard" class="back-button">
            Back to Dashboard
        </a>

        <form action="/GymSlotManagement/deleteMember"
              method="post"
              onsubmit="return confirm('Are you sure you want to delete this member?');">

            <label>Member Email</label>

            <input type="email" name="email"
                   placeholder="Enter member email" required>

            <button type="submit">Delete Member</button>

        </form>

        <%
        String message = (String) request.getAttribute("message");

        if (message != null) {
        %>
            <p class="message"><%=message%></p>
        <%
        }
        %>

    </div>

</body>
</html>
