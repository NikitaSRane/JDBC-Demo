package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertMultipleDemo3 {

	public static void main(String[] args) {
		
		// create class
		Student s1 = new Student();
		s1.setId(5);
		s1.setName("Ramesh");
		s1.setMarks(55);
		
		try
		{
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			Statement st =con.createStatement();
			st.execute("insert into student values('"+s1.getId()+"','"+s1.getName()+"','"+s1.getMarks()+"')"); // static sql with variables + concatenation
			System.out.println("Row inserted");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

}
