package Com;

import java.sql.Connection;
import java.sql.DriverManager;

public class Launch {

	public static void main(String[] args) {
		
		try {
			//  Mysql Driver loaded and Registered.
			Class.forName("com.mysql.jdbc.Driver");
			
			String url = "jdbc:mysql://localhost:3306";
			String userName = "root";
			String password = "";
			
			//  Factory Design Pattern
		  Connection con  = 	DriverManager.getConnection(url,userName,password);
		  System.out.println("Sucessfuly connnected.....");
		  
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
