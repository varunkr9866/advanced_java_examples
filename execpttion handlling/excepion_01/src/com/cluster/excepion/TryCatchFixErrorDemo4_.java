package com.cluster.excepion;

class Hello
{
	void m1(int x, int y)
	{
		int z = x/y;
		System.out.println("Result of division is " + z);
	}
	
}
public class TryCatchFixErrorDemo4_ {
	public static void main(String[] args) {
		System.out.println("Begin main");
		Hello h = new Hello();
		
		try
		{
			System.out.println("Begin try");
			int a = 10;
			int b = 0;
			h.m1(a, b);
			System.out.println("End try");
		}
		
		catch(ArithmeticException e)
		{
			System.out.println("Please provide proper values");
			int p  = 10;
			int q = 2;
			h.m1(p,q);
			
		}
		
		System.out.println("End main");
	}

}
