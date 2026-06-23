package com.contacts;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/contacts")
public class ListContactsServlet extends HttpServlet {

    private final ContactDAO dao = new ContactDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String search = req.getParameter("search");

        try {
            if (search != null && !search.isBlank()) {
                req.setAttribute("contacts", dao.searchContacts(search.trim()));
                req.setAttribute("search", search.trim());
            } else {
                req.setAttribute("contacts", dao.getAllContacts());
            }
        } catch (SQLException e) {
            throw new ServletException("Database error: " + e.getMessage(), e);
        }

        req.getRequestDispatcher("/WEB-INF/views/contact-list.jsp").forward(req, resp);
    }
}