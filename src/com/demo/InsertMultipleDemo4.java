package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Arrays;
import java.util.List;

public class InsertMultipleDemo4 {

	public static void main(String[] args) {
		// create class
				Student s1 = new Student();
				s1.setId(7);
				s1.setName("Seema");
				s1.setMarks(58.25f);
				
				Student s2 = new Student();
				s2.setId(8);
				s2.setName("Rahul");
				s2.setMarks(78.36f);
				
				Student s3 = new Student();
				s3.setId(9);
				s3.setName("Soham");
				s3.setMarks(65.21f);
				
				// convert to list
				List<Student> list = Arrays.asList(s1,s2,s3);
				
				try
				{
					Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
					Statement st =con.createStatement();
					
					for(Student s : list)
					{
						st.execute("insert into student values('"+s.getId()+"','"+s.getName()+"','"+s.getMarks()+"')"); // static sql + concatenation
					}
					System.out.println("Rows inserted");
					
				}
				catch(SQLException e)
				{
					e.printStackTrace();
				}

	}

}
