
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

@WebServlet("/availableSeats")
public class AvailableSeatsServlet extends HttpServlet {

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

            int gymId = 0; //member has not selected the any gym yet

            if (request.getParameter("gymId") != null) {
                gymId = Integer.parseInt(request.getParameter("gymId"));
            }

            List<GymSeat> seats = null;

            if (gymId != 0) {
                seats = dao.viewSeats(gymId);
            }

            request.setAttribute("gyms", gyms);
            request.setAttribute("seats", seats);
            request.setAttribute("selectedGym", gymId);
            request.setAttribute("dao", dao);

            RequestDispatcher rd =
                    request.getRequestDispatcher("/member/available-seats.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login first");

            RequestDispatcher rd =
                    request.getRequestDispatcher("/member/member-login.jsp");

            rd.forward(request, response);
        }
    }
}
