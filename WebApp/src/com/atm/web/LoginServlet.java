package com.atm.web;
import com.atm.dao.UserDAO; import com.atm.model.User; import javax.servlet.*; import javax.servlet.http.*; import java.io.IOException;
public class LoginServlet extends HttpServlet {
    private UserDAO dao = new UserDAO();
    @Override protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            String pin = req.getParameter("pin");
            User u = dao.findById(id);
            if (u != null && u.getPin().equals(pin)) {
                req.getSession().setAttribute("user", u);
                resp.sendRedirect("dashboard.jsp");
            } else {
                req.setAttribute("error", "Invalid credentials");
                req.getRequestDispatcher("login.jsp").forward(req, resp);
            }
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
