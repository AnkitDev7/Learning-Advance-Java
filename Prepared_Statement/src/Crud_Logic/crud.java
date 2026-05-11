package Crud_Logic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import Connection_Factory.Lunch;

public class crud {

	public crud() {
		CreateTable();
	}

	public void CreateTable() {
		
		Connection connection = null;
		Statement statement = null;
		
		try {
			connection = Lunch.getConnection();  // Connection Manage 
			System.out.println(connection);
			
			 String sqlQuery = " CREATE TABLE IF NOT EXISTS Student(Enrolment_no INT AUTO_INCREMENT PRIMARY KEY,"
			    		+ "COURSE varchar(20) NOT NULL ," 
			    		+   " PASSWORD varchar(30) , "
			    		+ " FULLNAME varchar(30) , "
			    		+ "ADDRESS varchar(100) , "
			    		+ "TUTTION_FEE int ) ; " ;
			 
			 statement = connection.createStatement();
			 statement.executeUpdate(sqlQuery);
			 
			 System.out.println("Table Created..........");
			 
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			Lunch.close(statement);
			Lunch.close(connection);
		}
	}
	
	public void Add_Student() {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			String sql = "insert into Student(Enrolment_no , COURSE , PASSWORD , FULLNAME , ADDRESS , TUTION_FEE)  values(?,?,?,?,?";
			
		   connection = Lunch.getConnection();
		  preparedStatement = connection.prepareStatement(sql);
		  
		  preparedStatement.executeQuery();
		  
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
