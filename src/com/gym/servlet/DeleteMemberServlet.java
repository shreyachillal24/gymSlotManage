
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

@WebServlet("/deleteMember")
public class DeleteMemberServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User admin = null;

        if (session != null) {
            admin = (User) session.getAttribute("user");
        }

        if (admin != null && "ADMIN".equals(admin.getRole())) {

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/delete-member.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login as admin first.");

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/admin-login.jsp");

            rd.forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        User admin = null;

        if (session != null) {
            admin = (User) session.getAttribute("user");
        }

        if (admin != null && "ADMIN".equals(admin.getRole())) {

            String email = request.getParameter("email").trim();

            UserDao dao = new UserDaoImp();

            boolean result = dao.deleteMember(email);

            if (result) {
                request.setAttribute("message",
                        "Member deleted successfully!");
            } else {
                request.setAttribute("message",
                        "Member not found. Please check the email.");
            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/delete-member.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login as admin first.");

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/admin-login.jsp");

            rd.forward(request, response);
        }
    }
}
