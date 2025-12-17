package com.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnectivity {
	public static Connection getConnection()
	{
		Connection con=null;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("Class loaded");
		try {
			con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","vote","vote");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
return con;		
}
	
	public static void main(String[] args) {
		System.out.println(getConnection());
	}
}