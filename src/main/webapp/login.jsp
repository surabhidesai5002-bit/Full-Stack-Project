<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
	<%
    	String userName = (String) session.getAttribute("userName");
    	%>
    <header>
        <h1>Login Here</h1>
        <p>Access your Account</p>
    </header>
    <nav>
            <a href="index.jsp">Home</a>
            <a href="register.jsp">Register</a>
            <a href="tasks.jsp">Tasks</a>
            <%if(userName == null){%>
            <a href="signup.jsp" id="signuplink">Sign Up</a>
            <a href="login.jsp" id="loginlink">Login</a>
            <%}else{%>
            <a href="logout">Logout</a>
            <%}%>
        </nav>
    <section>
        <form class="form-box" action = "login" method ="post">
            <label>Email</label>
            <input type="email" id="email" name = "email">
            <label>Password</label>
            <input type="password" id="password" name = "pass">
            <button type="submit">Login</button>
        </form>
    </section>
    <script src="script.js"></script>
</body>
</html>