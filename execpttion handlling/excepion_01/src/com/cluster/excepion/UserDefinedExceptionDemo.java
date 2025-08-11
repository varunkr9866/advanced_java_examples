package com.cluster.excepion;

class StudentNotFoundException extends Exception
{
	String msg;
	
	StudentNotFoundException(int sid)
	{
		msg = "Student ID no " + sid + "is not valid";
	}

	public String toString()  //overriding class Object
	{
		return msg;
	}

}

class Student
{
	void checkStudent(int id)throws StudentNotFoundException
	{
		if (id < 50)
		{
			System.out.println("Student id no " + id + "is valid" );
		}
		else
		{
			throw new StudentNotFoundException(id);
		}

	}
}

public class UserDefinedExceptionDemo {
	public static void main(String[] args) {
		try
		{
			Student s = new Student();
			s.checkStudent(76);
			
		}
		catch (StudentNotFoundException e)
		{
			System.out.println("Inside catch " + e);
		//	e.printStackTrace();
		}

	}
}
