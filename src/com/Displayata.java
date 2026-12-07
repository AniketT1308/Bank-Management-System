package com;

import java.sql.*;
//database show 

public class Displayata {
	public static void main(String args[])throws Exception
	{
		Connection con;
		PreparedStatement ps;
		ResultSet rs;
		Class.forName("com.mysql.cj.jdbc.Driver");
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/aniket","root","ani@123");
    	ps=	con.prepareStatement("select * from emp");
    	rs=ps.executeQuery();
    	while(rs.next())
    	{
    		System.out.print(rs.getString(1)+"\t");
    		System.out.print(rs.getString(2)+"\t");
    		System.out.print(rs.getString(3)+"\t");
    		System.out.println(rs.getString(4));
    	}
    	
	}

}
