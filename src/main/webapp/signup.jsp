<!DOCTYPE html>
<html>
<head>
    <title>Student Productivity Portal</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<%
    	String userName = (String) session.getAttribute("userName");
    	%>
    <header>
        <h1>Create your Account</h1>
        <p>Register Here!</p>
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
            <form class="form-box" action="signup" method="post">

		    <label>Full Name</label>
		    <input type="text" id="name" name="name" required>
		
		    <label>Email</label>
		    <input type="email" id="email" name="email" required>
		
		    <label>Password</label>
		    <input type="password" id="password" name="pass" required>
		
		    <button type="submit">Submit</button>

</form>
        </section>
        <script src="script.js"></script>
</body>
</html>