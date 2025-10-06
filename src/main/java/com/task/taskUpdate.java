package com.task;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class taskUpdate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/palle";
		String un="root";
		String pass="Rafi@4012";
		String b="update product set price=6777 where id=5";
		Connection con=null;
		Statement stmt=null;
		
		try{
	    	   Class.forName("com.mysql.cj.jdbc.Driver");
	    	   System.out.println("Drive Loaded successfully");
	    	   con=DriverManager.getConnection(url,un,pass);
	    	   System.out.println("connection established");
	    	   stmt=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,0);
	    	   stmt.executeUpdate(b);

	    	   System.out.println("Success");
	    	   }
	       catch(ClassNotFoundException e) {
	    	   e.printStackTrace();
	       }
	       catch(SQLException e) {
	    	   System.out.println("Connection failed");
	    	   
	       }
	       try {
		   stmt.close();
		   con.close();
	       }
	       catch(SQLException e) {
	    	   System.out.println("Connection failed");
	       }

	}

}
