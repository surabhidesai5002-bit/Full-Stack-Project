package controller;

import java.io.IOException;

import dao.RegistrationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Registration;

@WebServlet("/registerCourse")
public class RegistrationServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String gender = request.getParameter("gender");
        String course = request.getParameter("course");

        String[] skillsArray = request.getParameterValues("skills");

        String skills = "";

        if (skillsArray != null) {
            skills = String.join(", ", skillsArray);
        }

        Registration registration = new Registration();
        registration.setName(name);
        registration.setEmail(email);
        registration.setPhone(phone);
        registration.setGender(gender);
        registration.setCourse(course);
        registration.setSkills(skills);

        RegistrationDAO dao = new RegistrationDAO();

        boolean status = dao.registerCourse(registration);

        if (status) {
            response.sendRedirect("index.jsp");
        } else {
            response.getWriter().println("Registration Failed!");
        }
    }
}