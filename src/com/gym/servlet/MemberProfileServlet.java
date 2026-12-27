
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

@WebServlet("/memberprofile")

public class MemberProfileServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false); //we just need to retrieve the logged in user not create the new session

        User u = null;

        if (session != null) {
            u = (User) session.getAttribute("user");
        }

        if (u != null) {

            RequestDispatcher rd =
                    req.getRequestDispatcher("/member/member-profile.jsp");

            rd.forward(req, resp);

        } else {

            RequestDispatcher rd =
                    req.getRequestDispatcher("/member/member-login.jsp");

            req.setAttribute("fail", "Please login first");

            rd.forward(req, resp);
        }
    }
}
