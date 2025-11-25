<html><body>
<h2>ATM Web - Login</h2>
<form method="post" action="LoginServlet">
User ID: <input name="id"/><br/>
PIN: <input name="pin" type="password"/><br/>
<input type="submit" value="Login"/>
</form>
<% if (request.getAttribute("error") != null) { %>
  <div style="color:red"><%= request.getAttribute("error") %></div>
<% } %>
</body></html>
