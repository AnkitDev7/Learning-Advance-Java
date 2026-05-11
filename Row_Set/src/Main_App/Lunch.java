package Main_App;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Lunch {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		Connection connection = null;
		
		try {
			String urlString = "jdbc:mysql://localhost:3306/Statement";
			String user = "root";
			String passwordString = "";
			
		   connection = DriverManager.getConnection(urlString,user,passwordString);
		   System.out.println(connection);
	
		 PreparedStatement preparedStatement =  connection.prepareStatement("select * from employee",ResultSet.TYPE_SCROLL_SENSITIVE  ,ResultSet.CONCUR_UPDATABLE);
		 ResultSet resultSet = preparedStatement.executeQuery();
		 
		 while(resultSet.next()) {	
			 
			 String fullname = resultSet.getString("fullname");
			 int sr = resultSet.getInt("sn");
			
			if (fullname.equals("qqq")) {
				resultSet.deleteRow();
			}else {
				System.out.println(resultSet.getInt("sn"));
				System.out.println(resultSet.getString("fullname"));
			}
			
		}
		 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
