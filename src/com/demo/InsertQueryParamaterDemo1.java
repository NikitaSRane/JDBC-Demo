package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

public class InsertQueryParamaterDemo1 {

	public static void main(String[] args){

		Student s1= new Student(11,"Rohit",36.45f);
		
		Student s2=new Student(12,"Riya",78.65f);
		
		List<Student> list = Arrays.asList(s1,s2);
		String sql="insert into student values(?,?,?)";
		try(Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/DB1","root","root");
			PreparedStatement st= con.prepareStatement(sql))
		{
			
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
		}  // try-with-resources connection closes here
	}

}
