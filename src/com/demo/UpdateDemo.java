package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateDemo {

	public static void main(String[] args) {
		try
		{
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			Statement st =con.createStatement();
			st.execute("update student set name= 'Rohit' where id= 5");			
			System.out.println("Rows updated");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

}
