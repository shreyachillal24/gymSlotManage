
package com.gym.servlet;

import java.io.IOException;
import java.util.List;

import com.gym.dao.BookingDao;
import com.gym.dao.BookingDaoImp;
import com.gym.model.Booking;
import com.gym.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cancelBooking")
public class CancelBookingServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        User u = null;

        if (session != null) {
            u = (User) session.getAttribute("user");
        }

        if (u != null && "MEMBER".equals(u.getRole())) {

            BookingDao dao = new BookingDaoImp();

            List<Booking> bookings =
                dao.viewMyBookings(u.getUserId());

            request.setAttribute("bookings", bookings);

            RequestDispatcher rd =
                request.getRequestDispatcher("/member/cancel-booking.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login first");

            RequestDispatcher rd =
                request.getRequestDispatcher("/member/member-login.jsp");

            rd.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        User u = null;

        if (session != null) {
            u = (User) session.getAttribute("user");
        }

        if (u != null && "MEMBER".equals(u.getRole())) {

            int bookingId =
                Integer.parseInt(request.getParameter("bookingId"));

            BookingDao dao = new BookingDaoImp();

            boolean result =
                dao.cancelBooking(bookingId, u.getUserId());

            if (result) {
                request.setAttribute("message",
                    "Booking cancelled successfully!");
            } else {
                request.setAttribute("message",
                    "Unable to cancel booking. It may already be completed or cancelled.");
            }

            List<Booking> bookings =
                dao.viewMyBookings(u.getUserId());

            request.setAttribute("bookings", bookings);

            RequestDispatcher rd =
                request.getRequestDispatcher("/member/cancel-booking.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login first");

            RequestDispatcher rd =
                request.getRequestDispatcher("/member/member-login.jsp");

            rd.forward(request, response);
        }
    }
}
