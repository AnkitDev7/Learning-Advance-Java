package callable;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

public class Lunch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String urlString = "jdbc:mysql://localhost:3306/Statement";
		String userString = "root";
		String password = "";
		
		Connection connection = null;
		try {
			
			connection = DriverManager.getConnection(urlString,userString,password);
			System.out.println("Succesful Connected..........");
			
		  CallableStatement callableStatement  = connection.prepareCall("{CALL Callable_Statement(?,?)}");
		  callableStatement.setString(1, "a%");
		  callableStatement.setInt(2, 500);
		  
		 ResultSet rSet =  callableStatement.executeQuery();
		 
		 while(rSet.next()) {
			System.out.println(rSet.getString("fullname"));
			System.out.println(rSet.getInt("salary"));
		}
		 
		  
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println(connection);

	}

}
