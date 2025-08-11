package com.cluster.excepion;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.SQLException;

class X
{
	void m1() throws IOException
	{
		
	}
}


class Y extends X
{
	void m1() throws FileNotFoundException
	{
		
	}
	
}

public class InterviewQuestionsDemo {
	public static void main(String[] args) throws Exception
	{
		try 
		{
		System.out.println("Begin main");
		//return;
		//throw new Exception();
		System.exit(0);
		}

		finally
		{
		System.out.println("End main");
		}

	}
}
