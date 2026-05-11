package Connection_pool;

import java.io.FileInputStream;
import java.sql.Connection;
import java.util.Properties;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class Lunch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HikariDataSource hikariDataSource = null;
		
		try {
		
			FileInputStream file = new FileInputStream("src/Myconfig.properties");
			Properties properties = new Properties(); // key value load
			properties.load(file);	
			
			// Connection Details  ---------> Hikari
			
			HikariConfig hikariConfig = new HikariConfig();
			hikariConfig.setJdbcUrl((String) properties.get("mysql.url"));
			hikariConfig.setUsername((String) properties.get("mysql.user"));
			hikariConfig.setPassword((String) properties.get("mysql.password"));
			
			hikariConfig.setMinimumIdle(20);
			hikariConfig.setMaximumPoolSize(100);
			
			
		   	 hikariDataSource = new HikariDataSource(hikariConfig);  // pool ready			
			Connection connection = hikariDataSource.getConnection();  // get from the pool
			System.out.println(connection);
			
			connection.close();  // Back to pool
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}finally {
			hikariDataSource.close();
		}
	}

}
