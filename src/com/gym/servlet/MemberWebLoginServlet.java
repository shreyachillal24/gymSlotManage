
package com.gym.servlet;

import java.io.IOException;

import com.gym.dao.UserDao;
import com.gym.dao.UserDaoImp;
import com.gym.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/memberlogin")

public class MemberWebLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse resp)
            throws ServletException, IOException {

        UserDao dao = new UserDaoImp(); //cause we have the login method inside userDaoImp 

        String email = req.getParameter("email");
        String password = req.getParameter("password");

        User u = dao.login(email, password, "MEMBER");

        HttpSession session = req.getSession(true);

        if (u != null) {

            session.setAttribute("user", u);

            RequestDispatcher rd =
                    req.getRequestDispatcher("/member/member-dashboard.jsp");

            req.setAttribute("success", "Login successful");

            rd.forward(req, resp);

        } else {

            RequestDispatcher rd =
                    req.getRequestDispatcher("/member/member-login.jsp");

            req.setAttribute("fail", "Invalid email or password");

            rd.forward(req, resp);
        }
    }
}
