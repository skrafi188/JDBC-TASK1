package com.task;

import java.sql.*;

public class jdbcTask {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/palle";
		String un="root";
		String pass="Rafi@4012";
		String a="create table product(id int primary key,name varchar(20),qnty int,price int);";
		Connection con=null;
		Statement  stmt=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Drive Loaded successfully");
	    	con=DriverManager.getConnection(url,un,pass);
	    	System.out.println("connection established");
	    	stmt=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,0);
	    	stmt.execute(a);
	    	System.out.println("Table created");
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
