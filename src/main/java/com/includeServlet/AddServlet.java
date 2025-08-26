package com.includeServlet;
import com.include.beans.Student;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

import com.include.factory.*;
import com.includeAction.StudentAction;
import java.util.*;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.*;
/**
 * Servlet implementation class AddServlet
 */
@WebServlet("/add")
public class AddServlet extends HttpServlet {
	
	public void init() throws ServletException{
		ConnectionFactory.getConnection();
		StudentActionFactory.getStudentAction();
		
	}
	
	private static final long serialVersionUID = 1L;
       
   
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		// TODO Auto-generated method stub
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String sid = request.getParameter("sid");
		String sname = request.getParameter("sname");
		String saddr = request.getParameter("addr");
		
		
			Student student = new Student();
			student.setSid(sid);
			student.setSname(sname);
			student.setSaddr(saddr);
			
			
			StudentAction studentAction = StudentActionFactory.getStudentAction();
			
			studentAction.addStudent(student);
			  
		List<Student> studentList = studentAction.getAllStudent();
		out.println("<html");
		out.println("<body>");
		out.println("<h1 style ='color: red; text-align: center'> DATA GET DYNAMIC   </h1>");
		
		out.println("<h2 style ='color: blue; text-align: center'> Student List </h2>");
		
		out.println("<table style ='margin-left:auto; margin-right:auto' border='1' ");
		
		
		out.println("<tr> <th> Student ID </th>   <th> Student Name </th>    <th> Student Address </th> </tr>  ");
		
		for(Student std :studentList)
		{
			out.println("<tr>");
			out.println("<td>"+ std.getSid()+ "</td>");
			out.println("<td>"+ std.getSname()+ "</td>");
			out.println("<td>"+ std.getSaddr()+ "</td>");
			out.println("</tr>");
		}
		
		
		out.println("</table><hr></body></html>");
		
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("/addform.html");
		requestDispatcher.include(request, response);

		
	}

}
