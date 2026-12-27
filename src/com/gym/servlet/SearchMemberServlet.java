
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

@WebServlet("/searchMember")
public class SearchMemberServlet extends HttpServlet {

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
                    request.getRequestDispatcher("/admin/search-member.jsp");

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

            String searchType = request.getParameter("searchType");
            String searchValue = request.getParameter("searchValue").trim();

            UserDao dao = new UserDaoImp();
            User member = null;

            if ("id".equals(searchType)) {
                int id = Integer.parseInt(searchValue);
                member = dao.searchById(id);
            } else if ("email".equals(searchType)) {
                member = dao.searchByEmail(searchValue);
            }

            if (member != null) {
                request.setAttribute("member", member);
            } else {
                request.setAttribute("message", "No member found.");
            }

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/search-member.jsp");

            rd.forward(request, response);

        } else {

            request.setAttribute("fail", "Please login as admin first.");

            RequestDispatcher rd =
                    request.getRequestDispatcher("/admin/admin-login.jsp");

            rd.forward(request, response);
        }
    }
}
