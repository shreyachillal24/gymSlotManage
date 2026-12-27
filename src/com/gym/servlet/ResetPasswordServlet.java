
package com.gym.servlet;

import java.io.IOException;

import com.gym.dao.UserDao;
import com.gym.dao.UserDaoImp;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/resetPassword")
public class ResetPasswordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDao dao = new UserDaoImp();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("resetEmail") == null ||
                session.getAttribute("resetRole") == null) {

            request.setAttribute("message",
                    "Please enter your registered email first.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/index.jsp");

            rd.forward(request, response);
            return;
        }

        RequestDispatcher rd = request.getRequestDispatcher(
                "/reset-password.jsp");

        rd.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("resetEmail") == null ||
                session.getAttribute("resetRole") == null) {

            request.setAttribute("message",
                    "Your password reset session has expired.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/index.jsp");

            rd.forward(request, response);
            return;
        }

        String email = (String) session.getAttribute("resetEmail");
        String role = (String) session.getAttribute("resetRole");

        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        if (password == null || confirmPassword == null ||
                password.trim().length() == 0) {

            request.setAttribute("message",
                    "Please enter both password fields.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/reset-password.jsp");

            rd.forward(request, response);
            return;
        }

        if (!password.equals(confirmPassword)) {

            request.setAttribute("message",
                    "Passwords do not match.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/reset-password.jsp");

            rd.forward(request, response);
            return;
        }

        boolean result = dao.updatePassword(email, password, role);

        if (result) {

            session.removeAttribute("resetEmail");
            session.removeAttribute("resetRole");

            request.setAttribute("success",
                    "Password updated successfully. Please login.");

            String page;

            if ("MEMBER".equals(role)) {
                page = "/member/member-auth.jsp";
            } else {
                page = "/admin/admin-auth.jsp";
            }

            RequestDispatcher rd = request.getRequestDispatcher(page);

            rd.forward(request, response);

        } else {

            request.setAttribute("message",
                    "Unable to update password. Please try again.");

            RequestDispatcher rd = request.getRequestDispatcher(
                    "/reset-password.jsp");

            rd.forward(request, response);
        }
    }
}
