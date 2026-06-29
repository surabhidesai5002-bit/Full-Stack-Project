package utility;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
	public static Connection getConnection(){
		Connection con = null;
		try {
			//load the driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            //establish connection
            con = DriverManager.getConnection(
                    "JDBC:mysql://localhost:3306/student_portal_cse",
                    "root",
                    "");
            System.out.println("database connected successfully");
		}catch(Exception e) {
			System.out.println("Connection Failed");
			e.printStackTrace();
		}
		return con;
	}
}
