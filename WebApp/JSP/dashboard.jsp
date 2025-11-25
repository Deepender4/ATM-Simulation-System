<html><body>
<h2>Dashboard</h2>
<% com.atm.model.User u = (com.atm.model.User)session.getAttribute("user"); %>
<p>Welcome, <%= u != null ? u.getName() : "Guest" %></p>
<a href="LogoutServlet">Logout</a>
</body></html>
