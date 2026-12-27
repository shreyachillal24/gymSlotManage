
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

@WebServlet("/adminsignup")
public class AdminWebSignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao dao = new UserDaoImp();

    private boolean isAdmin(HttpServletRequest request) {

        HttpSession session = request.getSession(false);

        if (session == null) {
            return false;
        }

        User u = (User) session.getAttribute("user");

        if (u == null || !"ADMIN".equals(u.getRole())) {
            return false;
        }

        return true;
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            request.setAttribute("fail",
                    "You are not authorized to access Admin Signup.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/admin/admin-login.jsp");
            rd.forward(request, response);
            return;
        }

        RequestDispatcher rd = request.getRequestDispatcher(
                "/admin/admin-signup.jsp");

        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        if (!isAdmin(request)) {
            request.setAttribute("fail",
                    "You are not authorized to register an Admin.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/admin/admin-login.jsp");
            rd.forward(request, response);
            return;
        }

        String name = request.getParameter("name").trim();
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password");

        if (name.length() == 0 || email.length() == 0 ||
                password == null || password.trim().length() == 0) {

            request.setAttribute("signupFail",
                    "Please fill all fields.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/admin/admin-signup.jsp");
            rd.forward(request, response);
            return;
        }

        User u = new User();

        u.setName(name);
        u.setEmail(email);
        u.setPassword(password);
        u.setRole("ADMIN");

        boolean result = dao.signup(u);

        if (result) {
            request.setAttribute("signupSuccess",
                    "Admin account created successfully.");

        } else {
            request.setAttribute("signupFail",
                    "Registration failed. Email may already exist.");
        }

        RequestDispatcher rd = request.getRequestDispatcher(
                "/admin/admin-signup.jsp");

        rd.forward(request, response);
    }
}
