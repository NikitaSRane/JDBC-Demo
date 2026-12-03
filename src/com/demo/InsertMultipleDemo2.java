package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertMultipleDemo2 {

	public static void main(String[] args) {
		
		int id=6;
		String name="Hari";
		float marks= 97.56f;
		
		try
		{
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			Statement st =con.createStatement();
			st.execute("insert into student values('"+id+"','"+name+"','"+marks+"')"); // static sql with variables + concatenation
			System.out.println("Rows inserted");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
