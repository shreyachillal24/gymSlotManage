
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

@WebServlet("/adminlogin")
public class AdminWebLoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDao dao = new UserDaoImp();

        User u = dao.login(email, password, "ADMIN");

        if (u != null) {

            HttpSession session = request.getSession();

            session.setAttribute("user", u);

            RequestDispatcher rd =
            		request.getRequestDispatcher("/admin/dashboard");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail",
                "Invalid admin email or password!");

            RequestDispatcher rd =
                request.getRequestDispatcher("/admin/admin-auth.jsp");

            rd.forward(request, response);
        }
    }
}
