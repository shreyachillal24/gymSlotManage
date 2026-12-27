
package com.gym.servlet;

import java.io.IOException;
import java.util.List;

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

@WebServlet("/viewMembers")
public class ViewMembersServlet extends HttpServlet {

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

            UserDao dao = new UserDaoImp();

            List<User> members = dao.viewAllMembers();

            request.setAttribute("members", members);

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/view-members.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login as admin first.");

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/admin-login.jsp");

            rd.forward(request, response);
        }
    }
}
