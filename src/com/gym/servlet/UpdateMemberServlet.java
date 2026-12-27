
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

@WebServlet("/updateMember")
public class UpdateMemberServlet extends HttpServlet {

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
                    request.getRequestDispatcher("/admin/update-member.jsp");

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

            String action = request.getParameter("action");

            UserDao dao = new UserDaoImp();

            if ("search".equals(action)) {

                int id = Integer.parseInt(request.getParameter("userId"));

                User member = dao.searchById(id);

                if (member != null) {
                    request.setAttribute("member", member);
                } else {
                    request.setAttribute("message", "Member not found.");
                }

            } else if ("update".equals(action)) {

                int id = Integer.parseInt(request.getParameter("userId"));

                String name = request.getParameter("name");
                String email = request.getParameter("email");

                User u = new User();

                u.setUserId(id);
                u.setName(name);
                u.setEmail(email);

                boolean result = dao.updateMember(u);

                if (result) {
                    request.setAttribute("message",
                            "Member details updated successfully!");

                    User updatedMember = dao.searchById(id);
                    request.setAttribute("member", updatedMember);

                } else {
                    request.setAttribute("message",
                            "Member update failed.");
                }
            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/update-member.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login as admin first.");

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/admin-login.jsp");

            rd.forward(request, response);
        }
    }
}
