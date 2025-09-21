<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="in.nbc.Entities.User" %>   <!-- import your User class -->
<html>
<head>
    <title>Profile page</title>
</head>
<body>
    <h1>Welcome to Profile Page</h1>

    <%
        User user = (User) session.getAttribute("loggedInUser");
        if (user != null) {
    %>
        <h2>Hello, <%= user.getName() %>!</h2>
        <p>Email: <%= user.getEmail() %></p>
        <p>Address: <%= user.getAddress() %></p>
        <a href="logout">Logout</a>
    <%
        } else {
    %>
        <p style="color:red;">You are not logged in. Please <a href="Login.html">Login</a>.</p>
    <%
        }
    %>

    <hr>
    <a href="Login.html">Login page</a> |
    <a href="register.html">Register page</a>
</body>
</html>
