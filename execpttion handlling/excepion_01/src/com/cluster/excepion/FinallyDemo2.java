package com.cluster.excepion;


class Test
{
	void m1(int x, int y)
	{
		System.out.println("Begin m1");
		int z = 0;
		try 
		{
			System.out.println("Inside try");
			z = x/y;
			System.out.println("Res of div is " + z);
		} 
		
		catch (ArithmeticException e) 
		{
			System.out.println("Inside catch");
		}
		
		finally
		{
			System.out.println("Inside finally");
		}
		
		System.out.println("End of m1");
	}
}

public class FinallyDemo2 {
	public static void main(String[] args) 
	{
		System.out.println("Begin main");
		Test t = new Test();
		t.m1(10, 5);
		System.out.println("End main");
	}
}
