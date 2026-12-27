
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

@WebServlet("/membersignup")
public class MemberWebSignupServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao dao = new UserDaoImp();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name").trim();
        String email = request.getParameter("email").trim();
        String password = request.getParameter("password");

        if (name.length() == 0 || email.length() == 0 ||
                password == null || password.trim().length() == 0) {

            request.setAttribute("signupFail", "Please fill all fields.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/member/member-auth.jsp");
            rd.forward(request, response);
            return;
        }

        User u = new User();

        u.setName(name);
        u.setEmail(email);
        u.setPassword(password);
        u.setRole("MEMBER");

        boolean result = dao.signup(u);

        if (result) {
            request.setAttribute("signupSuccess",
                    "Account created successfully. Please login.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/member/member-auth.jsp");
            rd.forward(request, response);

        } else {
            request.setAttribute("signupFail",
                    "Registration failed. This email may already be registered.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/member/member-auth.jsp");
            rd.forward(request, response);
        }
    }
}
