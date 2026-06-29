package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import model.Registration;
import utility.DBConnection;

public class RegistrationDAO {

    public boolean registerCourse(Registration registration) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String query = "INSERT INTO registrations(name,email,phone,gender,course,skills) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, registration.getName());
            ps.setString(2, registration.getEmail());
            ps.setString(3, registration.getPhone());
            ps.setString(4, registration.getGender());
            ps.setString(5, registration.getCourse());
            ps.setString(6, registration.getSkills());

            int rowsInserted = ps.executeUpdate();

            if (rowsInserted > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}