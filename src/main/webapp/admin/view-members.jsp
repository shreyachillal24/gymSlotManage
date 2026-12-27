
<%@ page import="java.util.List" %>
<%@ page import="com.gym.model.User" %>

<%
List<User> members = (List<User>) request.getAttribute("members");
%>

<!DOCTYPE html>
<html>
<head>
    <title>View All Members</title>
    <link rel="stylesheet" href="/GymSlotManagement/css/view-members.css">
</head>
<body>

    <h2>All Registered Members</h2>

    <a href="/GymSlotManagement/admin/dashboard">Back to Dashboard</a>

    <table>
        <tr>
            <th>Member ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Role</th>
            <th>Created At</th>
        </tr>

        <%
        if (members != null && !members.isEmpty()) {
            for (User u : members) {
        %>

        <tr>
            <td><%=u.getUserId()%></td>
            <td><%=u.getName()%></td>
            <td><%=u.getEmail()%></td>
            <td><%=u.getRole()%></td>
            <td><%=u.getCreatedAt()%></td>
        </tr>

        <%
            }
        } else {
        %>

        <tr>
            <td colspan="5">No members found.</td>
        </tr>

        <%
        }
        %>

    </table>

</body>
</html>
