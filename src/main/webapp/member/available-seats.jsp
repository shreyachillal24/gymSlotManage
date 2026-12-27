
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.gym.model.Gym" %>
<%@ page import="com.gym.model.GymSeat" %>
<%@ page import="com.gym.dao.BookingDao" %>


<%
List<Gym> gyms = (List<Gym>) request.getAttribute("gyms");

List<GymSeat> seats =
    (List<GymSeat>) request.getAttribute("seats");

Integer selectedGym =
    (Integer) request.getAttribute("selectedGym");

BookingDao dao =
    (BookingDao) request.getAttribute("dao");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Available Seats</title>

<link rel="stylesheet" href="/GymSlotManagement/css/available-seats.css">
</head>

<body>

<div class="seats-container">

    <div class="header">
        <h1>Available Seats</h1>
        <p>Select a gym to view its seats.</p>
    </div>

    <div class="gym-section">
        <h2>Choose Your Gym</h2>

        <div class="gym-list">
            <% for (Gym g : gyms) { %>

                <a href="availableSeats?gymId=<%=g.getGymId()%>"
                   class="gym-card">

                    <h3><%=g.getGymName()%></h3>
                    <p>View available seats</p>

                </a>

            <% } %>
        </div>
    </div>

    <% if (selectedGym != 0 && seats != null) { %>

        <div class="seat-section">

            <h2>Seats in Selected Gym</h2>

            <table class="seat-table">

                <tr>
                    <th>Seat ID</th>
                    <th>Seat Name</th>
                    <th>Status</th>
                </tr>

                <% for (GymSeat seat : seats) {
                    boolean available =
                        dao.checkAvailability(seat.getSeatId());
                %>

                    <tr>
                        <td><%=seat.getSeatId()%></td>
                        <td><%=seat.getSeatName()%></td>

                        <td>
                            <% if (available) { %>
                                <span class="available">Available</span>
                            <% } else { %>
                                <span class="booked">Booked</span>
                            <% } %>
                        </td>
                    </tr>

                <% } %>

            </table>

        </div>

    <% } %>

    <a href="/GymSlotManagement/member/dashboard" class="back-button">
    Back to Dashboard
</a>

</div>

</body>
</html>
