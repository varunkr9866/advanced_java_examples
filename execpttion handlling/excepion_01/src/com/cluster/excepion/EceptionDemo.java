package com.cluster.excepion;

public class EceptionDemo {

	public static void main(String[] args) {
		int x = 19;
		int y = 19;
		int z = 0;
		System.out.println("Beginnig");
		try {
			int d = x/y;
			System.out.println("Result is : " +d);
		} catch (ArithmeticException e) {
			System.out.println("Please Give Valid Inputs");
		}
		System.out.println("I Love Java");
	}
}
