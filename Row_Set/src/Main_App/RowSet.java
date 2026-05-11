package Main_App;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.RowSetProvider;

public class RowSet {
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
		 
		     CachedRowSet cachedRowSet =  RowSetProvider.newFactory().createCachedRowSet();
		     cachedRowSet.populate(resultSet);  // cache memory  // ofline(not connected ) 
		 
		 while(cachedRowSet.next()) {	
			 
			 String fullname = cachedRowSet.getString("fullname");
			 int sr = cachedRowSet.getInt("sn");
			
			if (fullname.equals("vvv")) {
				cachedRowSet.deleteRow();
			}

		}
		 
			test(cachedRowSet);	
		 
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public static void test(CachedRowSet cachedRowSet) {
		try {
			cachedRowSet.beforeFirst();
			
			 while(cachedRowSet.next()) {	
				 
				 String fullname = cachedRowSet.getString("fullname");
				 int sr = cachedRowSet.getInt("sn");
				
				 System.out.println(sr);
				 System.out.println(fullname);
			}
			 
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
	}
}
