package controller;

import java.io.IOException;

import dao.TaskDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteTask")
public class DeleteTaskSevlet extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int taskId = Integer.parseInt(request.getParameter("id"));
		TaskDAO dao = new TaskDAO();
		boolean status = dao.deleteTask(taskId);
		if(status) {
			response.sendRedirect("tasks.jsp");
		}else {
			response.getWriter().print("Delete Failed");
		}
	}

}
