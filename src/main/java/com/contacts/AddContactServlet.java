package com.contacts;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.Map;

@WebServlet("/add")
public class AddContactServlet extends HttpServlet {

    private final ContactDAO     dao       = new ContactDAOImpl();
    private final ContactValidator validator = new ContactValidator();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/add-contact.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");
        String name  = req.getParameter("name");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");

        Map<String, String> errors = validator.validate(name, email, phone);

        if (!errors.isEmpty()) {
            req.setAttribute("errors", errors);
            req.setAttribute("name",  name);
            req.setAttribute("email", email);
            req.setAttribute("phone", phone);
            req.getRequestDispatcher("/WEB-INF/views/add-contact.jsp").forward(req, resp);
            return;
        }

        try {
            dao.addContact(new Contact(name.trim(), email.trim(), phone.trim()));
            resp.sendRedirect(req.getContextPath() + "/contacts");
        } catch (SQLException e) {
            // Duplicate email check
            if (e.getSQLState() != null && e.getSQLState().equals("23000")) {
                errors.put("email", "This email already exists in the database.");
                req.setAttribute("errors", errors);
                req.setAttribute("name",  name);
                req.setAttribute("email", email);
                req.setAttribute("phone", phone);
                req.getRequestDispatcher("/WEB-INF/views/add-contact.jsp").forward(req, resp);
            } else {
                throw new ServletException("Database error: " + e.getMessage(), e);
            }
        }
    }
}