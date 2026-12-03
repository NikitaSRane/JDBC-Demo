package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class createTableDemo {

	public static void main(String[] args) {

		try
		{
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			Statement st =con.createStatement();
			st.execute("create table employees(id int, name varchar(20), salary float)");
			System.out.println("Table created");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

}
