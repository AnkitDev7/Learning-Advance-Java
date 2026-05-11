package tech.codeHunt.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class ConnectionFactory {
	
	private static final String DB_URL = "jdbc:mysql://localhost:3306/Statement ";
	private static final String DB_USER = "root";
	private static final String DB_PASSWORD = "";
	
	public static Connection getConnection() {
		
		Connection connection = null;
		
		try {
			connection = DriverManager.getConnection(DB_URL, DB_USER , DB_PASSWORD);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return connection;
		
	}
	
	public static void close(AutoCloseable resourse) {
		try {
			if (resourse != null ) {
				resourse.close();
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
	}
	
}
