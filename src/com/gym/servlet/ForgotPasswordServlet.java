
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

@WebServlet("/forgotPassword")
public class ForgotPasswordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao dao = new UserDaoImp();

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email").trim();
        String role = request.getParameter("role");

        if (!"MEMBER".equals(role) && !"ADMIN".equals(role)) {

            request.setAttribute("message", "Invalid account type.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/index.jsp");
            rd.forward(request, response);
            return;
        }

        User u = dao.searchByEmailAndRole(email, role);

        if (u == null) {

            request.setAttribute("message",
                    "Email address not found. Please check your email.");

            String page;

            if ("MEMBER".equals(role)) {
                page = "/member/forgot-password.jsp";
            } else {
                page = "/admin/forgot-password.jsp";
            }

            RequestDispatcher rd = request.getRequestDispatcher(page);
            rd.forward(request, response);
            return;
        }

        
        
        HttpSession session = request.getSession();

        session.setAttribute("resetEmail", email);
        session.setAttribute("resetRole", role);

        RequestDispatcher rd = request.getRequestDispatcher(
                "/reset-password.jsp");

        rd.forward(request, response);
    }
}
