
package com.gym.servlet;

import java.io.IOException;

import com.gym.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/member/dashboard")
public class MemberDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        User user = null;

        if (session != null) {
            user = (User) session.getAttribute("user");
        }

        if (user != null && "MEMBER".equals(user.getRole())) {

            RequestDispatcher rd =
                    request.getRequestDispatcher("/member/member-dashboard.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login first");

            RequestDispatcher rd =
                    request.getRequestDispatcher("/member/member-login.jsp");

            rd.forward(request, response);
        }
    }
}
