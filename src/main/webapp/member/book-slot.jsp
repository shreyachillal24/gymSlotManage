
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
<title>Book Gym Slot</title>

<link rel="stylesheet"
    href="/GymSlotManagement/css/book-slot.css">

</head>
<body>

<%
String message = (String) request.getAttribute("message");

if (message != null) {
%>
    <p class="booking-message"><%=message%></p>
<%
}
%>

<div class="booking-container">

    <div class="header">
        <h1>Book Your Gym Slot</h1>
        <p>Select your gym, seat and workout duration.</p>
    </div>

    <div class="booking-section">

        <h2>1. Choose Your Gym</h2>

        <div class="gym-list">

            <% for (Gym g : gyms) { %>

                <a href="/GymSlotManagement/bookSlot?gymId=<%=g.getGymId()%>"
                   class="gym-card">

                    <h3><%=g.getGymName()%></h3>
                    <p>Select this gym</p>

                </a>

            <% } %>

        </div>

    </div>

    <% if (selectedGym != null && selectedGym != 0 && seats != null) { %>
    
    		<form action="/GymSlotManagement/bookSlot" method="post">

    <input type="hidden" name="gymId"
           value="<%=selectedGym%>">

        <div class="booking-section">

    <h2>2. Choose Your Seat</h2>

    <div class="seat-list">

        <% for (GymSeat seat : seats) {

            boolean available =
                dao.checkAvailability(seat.getSeatId());

        %>

            <label class="seat-card">

                <% if (available) { %>

                    <input type="radio"
                           name="seatId"
                           value="<%=seat.getSeatId()%>" required>

                    <h3><%=seat.getSeatName()%></h3>

                    <p class="available">Available</p>

                <% } else { %>

                    <h3><%=seat.getSeatName()%></h3>

                    <p class="booked">Booked</p>

                <% } %>

            </label>

        <% } %>

    </div>

</div>

        <div class="booking-section">

            <h2>3. Choose Duration</h2>

            <select id="duration" name="duration" required>
    <option value="1">1 Minute</option>
    <option value="2">2 Minutes</option>
    <option value="5">5 Minutes</option>
    <option value="10">10 Minutes</option>
    <option value="30">30 Minutes</option>
    <option value="60">60 Minutes</option>
    <option value="120">120 Minutes</option>
</select>

        </div>

        <button type="submit" class="confirm-button">
    Confirm Booking
</button>

</form>

    <% } %>

    <a href="/GymSlotManagement/member/dashboard"
       class="back-button">
        Back to Dashboard
    </a>

</div>

</body>
</html>
