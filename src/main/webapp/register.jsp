<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <title>Student Productivity Portal</title>
    <link rel="stylesheet" href="style.css">
</head>

<body>

<%
    String userName = (String) session.getAttribute("userName");
    String userEmail = (String) session.getAttribute("userEmail");
%>

<header>
    <h1>Enroll for a New Course right now!</h1>
    <p>Register for a New Course Here!</p>
</header>

<nav>
    <a href="index.jsp">Home</a>
    <a href="register.jsp">Register</a>
    <a href="tasks.jsp">Tasks</a>

    <% if(userName == null){ %>
        <a href="signup.jsp" id="signuplink">Sign Up</a>
        <a href="login.jsp" id="loginlink">Login</a>
    <% } else { %>
        <a href="logout">Logout</a>
    <% } %>
</nav>

<section>

    <form class="form-box" action="registerCourse" method="post">

        <label>Full Name</label>
        <input type="text" name="name" value="<%= userName %>" readonly required>

        <label>Email</label>
        <input type="email" name="email" value="<%= userEmail %>" readonly required>

        <label>Phone</label>
        <input type="tel" name="phone" required>

        <label>Gender</label>

        <div class="sub-element">
            <input type="radio" name="gender" value="Male" required> Male
            <input type="radio" name="gender" value="Female"> Female
        </div>

        <label>Select Course</label>

        <select name="course" required>
            <option value="">--Select Course--</option>
            <option value="Java DSA">Java DSA</option>
            <option value="Full Stack">Full Stack</option>
            <option value="SQL">SQL</option>
            <option value="Python">Python</option>
        </select>

        <label>Skills</label>

        <div class="sub-element">
            <input type="checkbox" name="skills" value="HTML"> HTML
            <input type="checkbox" name="skills" value="CSS"> CSS
            <input type="checkbox" name="skills" value="JavaScript"> JavaScript
        </div>

        <button type="submit">Register</button>

    </form>

</section>

<footer>
    <h3>Thanks</h3>
    <p>© Student Productivity Portal</p>
</footer>

<script src="script.js"></script>

</body>
</html>