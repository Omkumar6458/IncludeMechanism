package com.includeAction;

import com.include.beans.*;
import com.include.factory.ConnectionFactory;

import java.sql.*;
import java.util.*;

public class StudentAction {
   public void addStudent(Student student)
   {
	   try {
		   Connection connection = ConnectionFactory.getConnection();
		   PreparedStatement preparedStatement = connection.prepareStatement(
				    "INSERT INTO STUDENT (SID, SNAME, SADDR) VALUES (?, ?, ?)"
				);

		   preparedStatement.setString(1, student.getSid());
		   preparedStatement.setString(2, student.getSname());
		   preparedStatement.setString(3, student.getSaddr());
		   
		   preparedStatement.executeUpdate();
		   
		   
	   }catch (Exception e)
	   {
		   e.printStackTrace();
	   }
	   
	   
	   
   }
   
   public List<Student> getAllStudent()
   {
	   List<Student> studentList = new ArrayList<Student>();
	   
	   
	   try {
		   Connection connection = ConnectionFactory.getConnection();
		   Statement statement = connection.createStatement();
		   
		   ResultSet resultSet = statement.executeQuery("select * from STUDENT");
		   
		   while(resultSet.next())
		   {
			   Student student = new Student();
			   student.setSid(resultSet.getString("SID"));
			   student.setSname(resultSet.getString("SNAME"));
			   student.setSaddr(resultSet.getString("SADDR"));
			   
			   studentList.add(student);
		   }
		   
	   }catch(Exception e)
	   {
		   e.printStackTrace();
	   }
	   
	   
	   
	   return studentList;
   }
   
   
   }

