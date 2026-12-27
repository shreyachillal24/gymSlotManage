
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.gym.model.Booking" %>

<%
List<Booking> bookings =
    (List<Booking>) request.getAttribute("bookings");

String message =
    (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Cancel Booking</title>

<link rel="stylesheet"
    href="/GymSlotManagement/css/cancel-booking.css">

</head>
<body>

<div class="cancel-container">

    <div class="header">
        <h1>Cancel Booking</h1>
        <p>Manage and cancel your gym reservations.</p>
    </div>

    <% if (message != null) { %>

        <p class="message"><%=message%></p>

    <% } %>

    <div class="booking-table-section">

        <table class="booking-table">

            <tr>
                <th>Booking ID</th>
                <th>Seat ID</th>
                <th>Booking Date</th>
                <th>Duration</th>
                <th>Status</th>
                <th>Action</th>
            </tr>

            <% if (bookings != null && !bookings.isEmpty()) { %>

                <% for (Booking b : bookings) {

                    long difference =
                        b.getEndTime().getTime() -
                        b.getStartTime().getTime();

                    long duration = difference / (60 * 1000);

                %>

                    <tr>

                        <td><%=b.getBookingId()%></td>

                        <td><%=b.getSeatId()%></td>

                        <td>
                            <%=new java.text.SimpleDateFormat("dd-MM-yyyy")
                                .format(b.getStartTime())%>
                        </td>

                        <td><%=duration%> min</td>

                        <td>

                            <% if ("BOOKED".equals(b.getStatus())) { %>

                                <span class="booked">Booked</span>

                            <% } else if ("COMPLETED".equals(b.getStatus())) { %>

                                <span class="completed">Completed</span>

                            <% } else { %>

                                <span class="cancelled">Cancelled</span>

                            <% } %>

                        </td>

                        <td>

                            <% if ("BOOKED".equals(b.getStatus())) { %>

                                <form action="/GymSlotManagement/cancelBooking"
                                      method="post">

                                    <input type="hidden"
                                           name="bookingId"
                                           value="<%=b.getBookingId()%>">

                                    <button type="submit"
                                            class="cancel-button">
                                        Cancel
                                    </button>

                                </form>

                            <% } else { %>

                                <span class="not-available">Not Available</span>

                            <% } %>

                        </td>

                    </tr>

                <% } %>

            <% } else { %>

                <tr>
                    <td colspan="6" class="empty-message">
                        You have no bookings yet.
                    </td>
                </tr>

            <% } %>

        </table>

    </div>

    <a href="/GymSlotManagement/member/dashboard"
       class="back-button">
        Back to Dashboard
    </a>

</div>

</body>
</html>
