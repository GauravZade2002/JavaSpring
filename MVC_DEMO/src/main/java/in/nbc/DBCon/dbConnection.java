package in.nbc.DBCon;

import java.sql.Connection;
import java.sql.DriverManager;

public class dbConnection {
	
	public static Connection getConnection() {
		Connection con = null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 con = (Connection) DriverManager.getConnection("jdbc:mysql://localhost:3306/mvc_demo","gaurav","password");
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return con;
	}
}
