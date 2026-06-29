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
            <h1>Student Productivity Portal</h1>
            <p>Manage your Daily Tasks Here!</p>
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
            <h2>
            	<% if (userName != null ){ %>
            	Welcome <%=userName %>! to your new Productivity Portal!
            	<% }else{ %>
            	Welcome students! to your new Productivity Portal!
            	<%}%>

            </h2>
            <div class="box">
                <p>This portal helps you in: </p>
                <div class="container">
                    <div>Track your daily tasks</div>
                    <div>Register to a new Course Online!</div>
                    <div>Keep all you Notes together! at one place right here!</div>
                </div>
            </div>
        </section>
        <footer>
            <h3>Thanks</h3>
            <p>S© Surabhi Desai</p>
        </footer>
        <script src="script.js"></script>
    </body>
</html>