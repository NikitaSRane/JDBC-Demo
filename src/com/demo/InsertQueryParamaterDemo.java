package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class InsertQueryParamaterDemo {

	public static void main(String[] args){

		Student s1= new Student();
		s1.setId(5);
		s1.setName("Priti");
		s1.setMarks(56.23f);
		
		Student s2=new Student();
		s2.setId(10);
		s2.setName("Pritam");
		s2.setMarks(95.45f);
		
		List<Student> list = Arrays.asList(s1,s2);
		
		try
		{
			Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			String sql="insert into student values(?,?,?)";
			
			PreparedStatement st= con.prepareStatement(sql);
			
			for(Student s : list)
			{
				st.setInt(1, s.getId());
				st.setString(2, s.getName());
				st.setFloat(3, s.getMarks());
				
				st.executeUpdate();
			}
			System.out.println("Data inserted");
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}

}
