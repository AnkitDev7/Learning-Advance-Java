package callable;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Transaction {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Connection connection = null;
		try {
			String urlString = "jdbc:mysql://localhost:3306/Statement";
			String userString = "root";
			String password = "";
			
		     connection = DriverManager.getConnection(urlString,userString,password);
			connection.setAutoCommit(false);
			
			
			String sqlString = "update employee set salary=? where username='ankit' ";
			PreparedStatement preparedStatement = connection.prepareStatement(sqlString);
			
			System.out.println("Enter new Salary :- ");
			preparedStatement.setInt(1,scanner.nextInt());
		   int executeUpdate1 =   preparedStatement.executeUpdate();
			System.out.println(executeUpdate1);
			
			Thread.sleep(10000);
			
			System.out.println("Enter new Salary :- ");
			preparedStatement.setInt(1,scanner.nextInt());		
			int executeUpdate2 =   preparedStatement.executeUpdate();
			System.out.println(executeUpdate2);
			preparedStatement.executeUpdate();
			
			Thread.sleep(10000);
			
			System.out.println("Enter new Salary :- ");
			preparedStatement.setInt(1,scanner.nextInt());		
			preparedStatement.executeUpdate();
			int executeUpdate3 =   preparedStatement.executeUpdate();
			System.out.println(executeUpdate3);
			
			connection.commit();
			
		} catch (Exception e) {
			// TODO: handle exception
			try {
				connection.rollback();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e.printStackTrace();
		}
	}
}
