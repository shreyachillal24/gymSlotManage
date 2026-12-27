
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

@WebServlet("/admin/dashboard")
public class AdminDashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        User u = null;

        if (session != null) {
            u = (User) session.getAttribute("user");
        }

        if (u != null && "ADMIN".equals(u.getRole())) {

            RequestDispatcher rd =
                request.getRequestDispatcher("/admin/admin-dashboard.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login as admin first.");

            RequestDispatcher rd =
                request.getRequestDispatcher("/admin/admin-auth.jsp");

            rd.forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        doGet(request, response);
    }
}
