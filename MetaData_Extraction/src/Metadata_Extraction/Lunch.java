package Metadata_Extraction;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Scanner;

public class Lunch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);
		Connection connection = null;
		
		try {
			String urlString = "jdbc:mysql://localhost:3306/Statement";
			String DB_URL = "root";
			String Password = "";
			
	        connection = DriverManager.getConnection(urlString,DB_URL,Password);
	        System.out.println(connection);
	        
	       DatabaseMetaData metaData = connection.getMetaData();   // factory Desogn Pattern
	       
	       String url2 = metaData.getURL();
	       System.out.println(url2);
	       
	       String userName2 =  metaData.getUserName();
	       System.out.println(userName2);
	       
	       String databaseProduct = metaData.getDatabaseProductName();
	       String databaseProductVersion = metaData.getDatabaseProductVersion();
	       int databaseMajorVersion = metaData.getDatabaseMajorVersion();
	       int ddatabaseMinorVersion = metaData.getDatabaseMinorVersion();
	       
	       System.out.println(databaseProduct);
	       System.out.println(databaseProductVersion);
	       System.out.println(databaseMajorVersion);
	       System.out.println(ddatabaseMinorVersion);
	       
	       String driverManager = metaData.getDriverName();
	       String driverVersion = metaData.getDriverVersion();
	       int driverMajorVersion = metaData.getDriverMajorVersion();
	       int driverMinorversion = metaData.getDriverMinorVersion();
	       
	       System.out.println(driverManager);
	       System.out.println(driverVersion);
	       System.out.println(driverMajorVersion);
	       System.out.println(driverMinorversion);
	       
	       int maxUserNameLength = metaData.getMaxUserNameLength();
	       System.out.println(maxUserNameLength);	       
	       
	       
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			try {
				connection.rollback();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
	}

}
