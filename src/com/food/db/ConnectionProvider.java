package com.food.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {
	 private static String driverName="oracle.jdbc.driver.OracleDriver";
	 private static String url="jdbc:oracle:thin:@localhost:1521:orcl";
	 private static String username="MYDB9AM";
	 private static String password="1234";
	 
	  private static Connection con=null;
	 
	  private ConnectionProvider() 
	  {
		   
	  }
	  
	    public static Connection getConnection() {
	    	 if(con==null) {
	    		try {
					Class.forName(driverName);
					con=DriverManager.getConnection(url, username, password);
				} 
	    		catch (ClassNotFoundException e) 
	    		{
					e.printStackTrace();
				} catch (SQLException e) {
					
					e.printStackTrace();
				}
	    	 }
	    	 return con;
	    }

}
