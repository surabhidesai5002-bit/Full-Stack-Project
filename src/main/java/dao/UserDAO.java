package dao;

import utility.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import model.User;
public class UserDAO {
	public boolean registerUser(User user) {
		boolean status=false;
		try {
			Connection con=DBConnection.getConnection();
			
			String query="INSERT INTO users(name,email,password)VALUES(?,?,?) ";
			
			PreparedStatement ps=con.prepareStatement(query);
			
			ps.setString(1, user.getName());
			ps.setString(2, user.getEmail());
			ps.setString(3, user.getPassword());
			
			int rowsInserted=ps.executeUpdate();
			if(rowsInserted>0) {
				status=true;
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		return status;
	}
	
	public User loginUser(String email, String password) {
	    User user = null;

	    try {
	        // Create connection
	        Connection con = DBConnection.getConnection();

	        // SQL Query
	        String query = "SELECT * FROM users WHERE email = ? AND password = ?";
	        PreparedStatement ps = con.prepareStatement(query);

	        // Set values from method parameters
	        ps.setString(1, email);
	        ps.setString(2, password);

	        // Execute query
	        ResultSet rs = ps.executeQuery();

	        // If user is found
	        if (rs.next()) {
	            user = new User();
	            user.setId(rs.getInt("id"));
	            user.setName(rs.getString("name"));
	            user.setEmail(rs.getString("email"));
	            user.setPassword(rs.getString("password"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return user;
		
	}
}