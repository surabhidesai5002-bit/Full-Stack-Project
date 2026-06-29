package utility;

import java.sql.Connection;

public class testConnection {
	public static void main(String[] args) {
		Connection con = DBConnection.getConnection();
		if(con != null) {
            System.out.println("Connection Successfull!");
        } else {
            System.out.println("Connection failed");
        }
	}
}
