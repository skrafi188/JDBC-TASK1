package com.task;
import java.sql.*;
import java.util.Scanner;

public class jdbcInsert {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://localhost:3306/palle";
		String un="root";
		String pass="Rafi@4012";
		String a="insert into product values(?,?,?,?)";
		String b="select * from product;";
		Connection con=null;
		Statement stmt=null;
		PreparedStatement  pstmt=null;
		ResultSet res=null;
		
		
       try{
    	   Class.forName("com.mysql.cj.jdbc.Driver");
    	   System.out.println("Drive Loaded successfully");
    	   con=DriverManager.getConnection(url,un,pass);
    	   System.out.println("connection established");
    	   stmt=con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,0);
    	   pstmt=con.prepareStatement(a);
    	   Scanner sc=new Scanner(System.in);
    	   System.out.println("Enter Id:");
    	   int id=sc.nextInt();
    	   System.out.println("Enter Product Name");
    	   String name=sc.next();
    	   System.out.println("Enter Quantity:");
    	   int qnty=sc.nextInt();
    	   System.out.println("Enter Price:");
    	   int price=sc.nextInt();
    	   
    	   sc.close();
    	   pstmt.setInt(1, id);
    	   pstmt.setString(2, name);
    	   pstmt.setInt(3,qnty);
    	   pstmt.setInt(4, price);
    	   pstmt.execute();
    	   res=stmt.executeQuery(b);
    	   while(res.next()) {
    		   System.out.println(res.getInt(1)+" "+res.getString(2)+" "+res.getInt(3)+" "+res.getInt(4));
    	   }
    	   }
       catch(ClassNotFoundException e) {
    	   e.printStackTrace();
       }
       catch(SQLException e) {
    	   System.out.println("Connection failed");
    	   
       }
       try {
	   stmt.close();
	   pstmt.close();
	   con.close();
	   res.close();
       }
       catch(SQLException e) {
    	   System.out.println("Connection failed");
       }
	}

}
