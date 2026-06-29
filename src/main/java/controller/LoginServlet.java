package controller;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String email=request.getParameter("email");
		String password=request.getParameter("pass");
		
		//calling userDAO loginUser()
		UserDAO dao = new UserDAO();
		
		User user = dao.loginUser(email,password);
		
		//if login succeeds
		if(user != null) {
			//create session
			HttpSession session = request.getSession();
			session.setAttribute("userId",user.getId());
			session.setAttribute("userName",user.getName());
			session.setAttribute("userEmail", user.getEmail());
			
			//redirect to form page
			response.sendRedirect("index.jsp");
			
		}else {//if login fails
			response.getWriter().println("Invalid email or password");
		}
	}
}

