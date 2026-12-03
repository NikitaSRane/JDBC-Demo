package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertDemo {

	public static void main(String[] args) {
		try
		{
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			Statement st =con.createStatement();
			st.execute("insert into student values(1,'Nikita',84)"); // static sql
			System.out.println("Row inserted");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
