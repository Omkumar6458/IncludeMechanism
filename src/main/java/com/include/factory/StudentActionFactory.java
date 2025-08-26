package com.include.factory;
import com.includeAction.*;
public class StudentActionFactory {
   
	private static StudentAction studentAction;
	
	
	static {
		studentAction = new StudentAction();
			
	}
	
	public static StudentAction getStudentAction()
	{
		return studentAction;
	}
}
