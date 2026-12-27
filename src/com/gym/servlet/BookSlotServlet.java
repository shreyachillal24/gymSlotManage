
package com.gym.servlet;

import java.io.IOException;
import java.util.List;

import com.gym.dao.BookingDao;
import com.gym.dao.BookingDaoImp;
import com.gym.model.Gym;
import com.gym.model.GymSeat;
import com.gym.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.sql.Timestamp;
import com.gym.model.Booking;

@WebServlet("/bookSlot")
public class BookSlotServlet extends HttpServlet {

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

            List<Gym> gyms = dao.viewGyms();

            List<GymSeat> seats = null;

            int gymId = 0;

            if (request.getParameter("gymId") != null) {
                gymId = Integer.parseInt(request.getParameter("gymId"));
                seats = dao.viewSeats(gymId);
            }

            request.setAttribute("gyms", gyms);
            request.setAttribute("seats", seats);
            request.setAttribute("selectedGym", gymId);
            request.setAttribute("dao", dao);

            RequestDispatcher rd =
                request.getRequestDispatcher("/member/book-slot.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login first");

            RequestDispatcher rd =
                request.getRequestDispatcher("/member/member-login.jsp");

            rd.forward(request, response);
        }
    }
    
//for booking 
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

        BookingDao dao = new BookingDaoImp();

        int gymId = Integer.parseInt(request.getParameter("gymId"));
        int seatId = Integer.parseInt(request.getParameter("seatId"));
        int duration = Integer.parseInt(request.getParameter("duration"));

        if (duration < 1 || duration > 120) {
            request.setAttribute("message", "Invalid duration selected.");
        } else {

            Timestamp startTime =
                new Timestamp(System.currentTimeMillis());

            Timestamp endTime =
                new Timestamp(startTime.getTime() + duration * 60L * 1000L);

            Booking b = new Booking();

            b.setUserId(u.getUserId());
            b.setSeatId(seatId);
            b.setStartTime(startTime);
            b.setEndTime(endTime);
            b.setStatus("BOOKED");

            boolean result = dao.bookSlot(b);

            if (result) {
                request.setAttribute("message",
                    "Your gym slot has been booked successfully!");
            } else {
                request.setAttribute("message",
                    "Booking failed. This seat may already be booked.");
            }
        }

        List<Gym> gyms = dao.viewGyms();
        List<GymSeat> seats = dao.viewSeats(gymId);

        request.setAttribute("gyms", gyms);
        request.setAttribute("seats", seats);
        request.setAttribute("selectedGym", gymId);
        request.setAttribute("dao", dao);

        RequestDispatcher rd =
            request.getRequestDispatcher("/member/book-slot.jsp");

        rd.forward(request, response);

    } else {

        request.setAttribute("fail", "Please login first");

        RequestDispatcher rd =
            request.getRequestDispatcher("/member/member-login.jsp");

        rd.forward(request, response);
    }
}

}
