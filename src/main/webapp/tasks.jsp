<%@page import="dao.TaskDAO" %>
<%@page import="model.Task" %>
<%@page import="java.util.List" %>
<%
	Integer userId = (Integer) session.getAttribute("userId");
	if(userId == null){
		response.sendRedirect("login.jsp");
		return;
	}
%>
<%
	TaskDAO dao = new TaskDAO();
	List<Task> taskList = dao.getTaskByUserId(userId);
%>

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
            <h1>Welcome to Daily Task Tracker</h1>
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
            <h3>Daily Tasks</h3>

            <div class="form-box">
            	<form action ="addTask" method = "post">
                <label> Add Task</label>
                <input type="text" name="taskName" required>
                <button type="submit"  style="display:block; margin:15px auto;">Add Task </button>
                </form>
            </div>
            <br>
            <table>
                <thead>
                    <tr>
                        <th>Task</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody id = "taskList">
                    <% for(Task task : taskList){ %>
                    	<tr>
                    		<td><%= task.getTaskName()%></td>
                    		<td>
	                    		<a href="deleteTask?id=<%= task.getId()%>">
	                    			<button>Delete</button>
	                    		</a>
                    		</td>
                    		
                    	</tr>
                    <%} %>
                </tbody>
            </table>
        </section>
        <footer>
            <h3>Thanks</h3>
            <p>S© Surabhi Desai</p>
        </footer>
        <script src="script.js"></script>
    </body>
</html>