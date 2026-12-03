package com.dao.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection
{
	private static final String url ="jdbc:mysql://localhost:3306/DB1";
	private static final String user="root";
	private static final String pass = "root";
	
	
	public static Connection createConnection()
	{
		Connection con = null;
		try
		{
			con = DriverManager.getConnection(url,user,pass);
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
		
		return con;
	}

}
