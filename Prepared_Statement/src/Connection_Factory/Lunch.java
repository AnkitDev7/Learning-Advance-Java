package Connection_Factory;

import java.sql.Connection;
import java.sql.DriverManager;

public class Lunch {
	
	private static final String DB_URL = "jdbc:mysql://localhost:3306/Prepared_Statement ";
	private static final String USERNAME = "root";
	private static final String PASSWORD = "";
	
	public static Connection getConnection() {
		
		Connection connection = null;
		
		try {
			connection = DriverManager.getConnection(DB_URL, USERNAME ,PASSWORD);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return connection;
		
	}
	
	public static void close(AutoCloseable autoClose) {
		if (autoClose != null ) {
			try {
				autoClose.close();
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	
}
