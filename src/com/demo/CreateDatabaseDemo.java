// java project 


package com.demo;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CreateDatabaseDemo {

	public static void main(String[] args) {
		try
		{
		Class.forName("com.mysql.cj.jdbc.Driver"); // register jdbc driver
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
		
		Statement st = con.createStatement();
		
		st.execute("create database DB1");
		
		System.out.println("DB1 created");
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

	}

}
