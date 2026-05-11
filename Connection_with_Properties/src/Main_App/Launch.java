package Main_App;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class Launch {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			
			while (true) {
				
				FileInputStream fileInputStream = new FileInputStream("src/Config/Configration.properties");
				Properties properties = new Properties();  // key value Loaded
				
				properties.load(fileInputStream);
				
				 String url =  (String) properties.get("mysql.DB_URL");
				 String User =  (String) properties.get("mysql.User");
				 String password =  (String) properties.get("mysql.password ");
				 
			     Connection connection = DriverManager.getConnection(url,User,password);
			     System.out.println(connection+"->" + connection.getCatalog());
			     Thread.sleep(2000);
			     
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
