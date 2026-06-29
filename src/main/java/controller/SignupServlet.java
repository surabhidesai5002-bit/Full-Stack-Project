package controller;

import java.io.IOException;

import dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;

@WebServlet("/signup")
public class SignupServlet extends HttpServlet{
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("pass");
		
		
		//creating the User objects
		User user=new User();
		user.setName(name);
		user.setEmail(email);
		user.setPassword(password);
		
		//call DAO
		UserDAO dao=new UserDAO();
		boolean status=dao.registerUser(user);
		if(status) {
			response.sendRedirect("login.jsp");
		}else {
			response.getWriter().println("Signup Failed!");
		}
	}
}