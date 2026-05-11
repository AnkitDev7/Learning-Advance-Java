package tech.codeHunt.crud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


import tech.codeHunt.dto.EmployeeDTO;
import tech.codeHunt.start.Launch;

public class Crud {
	
	public Crud() {	
		createTable();			
	}

	public void createTable() {
		
		Connection connection = null;
		Statement statement = null;
		try {
			connection = ConnectionFactory.getConnection();  //  Connection Manage
			System.out.println(connection);
			
		    String sqlString = " CREATE TABLE IF NOT EXISTS employee(sn INT AUTO_INCREMENT PRIMARY KEY,"
		    		+ "USERNAME varchar(20) NOT NULL UNIQUE ," 
		    		+   " PASSWORD varchar(30) , "
		    		+ " FULLNAME varchar(30) , "
		    		+ "ADDRESS varchar(100) , "
		    		+ "SALARY int ) ; " ;
		    
		   statement = connection.createStatement();
		   statement.executeUpdate(sqlString);              
		   System.out.println("Table Created..........");
			
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(connection);
			ConnectionFactory.close(statement);		
		}
		
	}
	
	public void insert(EmployeeDTO employeeDTO) {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			String sql = "insert into employee(username,password,fullname,address,salary) values(?,?,?,?,?)";
			
			connection = ConnectionFactory.getConnection();
			System.out.println(connection);
		   preparedStatement =  connection.prepareStatement(sql);  // compile --> Database
		   
		   preparedStatement.setString(1,employeeDTO.getUsername() );
		   preparedStatement.setString(2,employeeDTO.getPassword() );
		   preparedStatement.setString(3, employeeDTO.getFullname() );
		   preparedStatement.setString(4,employeeDTO.getAddress() );
		   preparedStatement.setInt(5,employeeDTO.getSalary() );
			
		   preparedStatement.executeUpdate();
			System.out.println("Data Inserted......");
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(connection);
			ConnectionFactory.close(preparedStatement);
		}
		
	}
	
	public void read(String username , String password ) {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		ResultSet resultSet = null;
		
		try {
			String sql = "select * from employee where username=?  and password=? ";
					
			connection = ConnectionFactory.getConnection();
			System.out.println(connection);
			
		     preparedStatement = connection.prepareStatement(sql);
		     
             preparedStatement.setString(1,username);
             preparedStatement.setString(2, password);
             
             resultSet = preparedStatement.executeQuery();	
             
            
            if (resultSet.next()) {
              int getsn = resultSet.getInt("sn");
              String getusername  =  resultSet.getString("username");
              String getpassword  =  resultSet.getString("password");
              String getfullname =  resultSet.getString("fullname");
              String getaddress  =  resultSet.getString("address");
              String getsalary  =  resultSet.getString("salary");
              
              System.out.println("SN :- " +getsn);
              System.out.println("UserName- " + getusername);
              System.out.println("Password :- " + getpassword);
              System.out.println("FulLName :- " + getfullname);
              System.out.println("Address :- " + getaddress);
              System.out.println("Salary :- " + getsalary);
              
			}else {
				System.out.println(" User Not Found ");
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(connection);
			ConnectionFactory.close(preparedStatement);
		}
		
		
	}
	
	public void update( String username , int salary)  {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			String sql = "update employee set username=? where salary=? ";
					
			connection = ConnectionFactory.getConnection();
			System.out.println(connection);
			
		     preparedStatement = connection.prepareStatement(sql);
		     
		     preparedStatement.setString(1,username);
		     preparedStatement.setInt(2, salary);
		     
            preparedStatement.executeUpdate();	
            
            System.out.println("Data Updated");
           			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(connection);
			ConnectionFactory.close(preparedStatement);
		}
		
	}
	
	public void delete(String username ) {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			String sql = " delete from employee  where username=? ";
					
			connection = ConnectionFactory.getConnection();
			System.out.println(connection);
			
		    preparedStatement = connection.prepareStatement(sql);
		    preparedStatement.setString(1, username);
		    
           int executeUpdate =  preparedStatement.executeUpdate();	 
           
           if (executeUpdate > 0) {
			System.out.println("Data Updated");
		}else {
			System.out.println("User Not found");
		}
            
        System.out.println("Data Deleted.....");
           			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			ConnectionFactory.close(connection);
			ConnectionFactory.close(preparedStatement);
		}
		
	}
	
	public void Test(String sql) {
		
		Connection connection = null;
		PreparedStatement preparedStatement = null;
		
		try {
			connection = ConnectionFactory.getConnection();
			preparedStatement = connection.prepareStatement(sql);
			
			boolean execute = preparedStatement.execute();
			if (execute) {
				ResultSet resultSet = preparedStatement.getResultSet();
				
			     if (resultSet.next()) {
		              int getsn = resultSet.getInt("sn");
		              String getusername  =  resultSet.getString("username");
		              String getpassword  =  resultSet.getString("password");
		              String getfullname =  resultSet.getString("fullname");
		              String getaddress  =  resultSet.getString("address");
		              String getsalary  =  resultSet.getString("salary");
		              
		              System.out.println("SN :- " +getsn);
		              System.out.println("UserName- " + getusername);
		              System.out.println("Password :- " + getpassword);
		              System.out.println("FulLName :- " + getfullname);
		              System.out.println("Address :- " + getaddress);
		              System.out.println("Salary :- " + getsalary);
		              
					}else {
						System.out.println(" User Not Found ");
					}
			}else {
			int  updataCount  = 	preparedStatement.getUpdateCount();
			System.out.println(updataCount);
			}
		} catch (SQLException e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		finally {
			// TODO: handle finally clause
			ConnectionFactory.close(preparedStatement);
			ConnectionFactory.close(connection);
		}
	}
}
