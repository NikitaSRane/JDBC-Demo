package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertMultipleDemo1 {

	public static void main(String[] args) {
		try
		{
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			Statement st =con.createStatement();
			st.execute("insert into student values(2,'sagar',82),(3,'Dhruvi',96),(4,'Reena',74)"); // static sql
			System.out.println("Rows inserted");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
