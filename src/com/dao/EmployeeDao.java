package com.dao;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.dao.entity.Employee;
import com.dao.util.DBConnection;

public class EmployeeDao {

	public void insertData(Employee employee)
	{
		try
		{
			Connection con = DBConnection.createConnection();
			Statement st = con.createStatement();
			st.execute("insert into employees values('"+employee.getId()+"','"+employee.getName()+"','"+employee.getAge()+"','"+employee.getGender()+"','"+employee.getDepartment()+"','"+employee.getSalary()+"')");
			System.out.println("Record inserted");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		
	}
	
	public static void main(String[] args) {
		
		EmployeeDao emp = new EmployeeDao();
		Employee employee1 = new Employee(1,"Nikita",32,"Female","IT",40000);
		emp.insertData(employee1);

	}

}
