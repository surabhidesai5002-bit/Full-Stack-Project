package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.Task;

import java.io.IOException;

import dao.TaskDAO;

@WebServlet("/addTask")
public class AddTaskServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String taskName = request.getParameter("taskName");
		
		//getting userId from session
		HttpSession session = request.getSession();
		Integer userId = (Integer) session.getAttribute("userId");
		
		//task object
		Task task = new Task();
		task.setUserId(userId);
		task.setTaskName(taskName);
		
		//calling dao
		TaskDAO dao = new TaskDAO();
		boolean status = dao.addTask(task);
		
		if(status) {
			response.sendRedirect("tasks.jsp");
		}else {
			response.getWriter().println("Task add failed"); 
		}
				
	}

}
