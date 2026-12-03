package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.List;

public class SelectDemo {

	public static void main(String[] args) {
		
		try
		{
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			Statement st =con.createStatement();
			ResultSet rs = st.executeQuery("select * from Student"); // return table
			
			while(rs.next())
			{
				// convert row values to dataype
				
				int id = rs.getInt("id");
				String name= rs.getString("name");
				float marks =  rs.getFloat("marks");
				
				System.out.println(id+" " + name+" " + marks);
				System.out.println("----------------------------------");
			}
			System.out.println("Rows Fetched");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}

	}

}
