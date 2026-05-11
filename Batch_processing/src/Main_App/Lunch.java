package Main_App;


import java.awt.Choice;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.Scanner;

import org.w3c.dom.ls.LSOutput;

public class Lunch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		Connection connection = null;
		
		try {
			String Db_url = "jdbc:mysql://localhost:3306/Statement";
			String user = "root";
			String password = "";
			
			connection = DriverManager.getConnection(Db_url,user,password);
			connection.setAutoCommit(false);
			System.out.println(connection);
			
			String sqlString = "insert into employee(username,password,fullname,address,salary) values(?,?,?,?,?) ";
			PreparedStatement preparedStatement = connection.prepareStatement(sqlString);
			
			while (true) {
			
			System.out.print("Enter your UserName :- ");
			String username = scanner.next();
			
			System.out.print("Enter your Password :- ");
			String  paSS = scanner.next();
			
			scanner.nextLine();
					
			System.out.print("Enter your FullName :- ");
			 String  fullname = scanner.nextLine();
			
			System.out.print("Enter your Address :- ");
			 String address = scanner.nextLine();
			
			System.out.print("Enter your Salary :- ");
		    int	salary = scanner.nextInt();
		    
		    preparedStatement.setString(1, username);
		    preparedStatement.setString(2, paSS);
		    preparedStatement.setString(3, fullname);
		    preparedStatement.setString(4, address);
		    preparedStatement.setInt(5, salary);
		    
		    preparedStatement.addBatch();
		    
		    System.out.println("Do you want 2 Insert more : (Y)");
		    String choiceString = scanner.next().trim().toUpperCase();
		    
		    if (!choiceString.equals("Y")) {
		      int [ ] executeBatch  = 	preparedStatement.executeBatch();
//		      Arrays.stream(executeBatch).forEach(n -> System.out.println(n));
		      System.out.println("Rows Inserted  :- " + executeBatch.length);
		      connection.commit();
				break;
			}
		    
			}
			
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
