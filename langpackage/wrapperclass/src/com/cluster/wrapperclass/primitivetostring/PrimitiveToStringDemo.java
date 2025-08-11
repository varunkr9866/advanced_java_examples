package com.cluster.wrapperclass.primitivetostring;

public class PrimitiveToStringDemo {
	public static void main(String[] args) {
		// Program to convert primitive to String
		
		//1)Using toString() method 
		//a) Using toString(primitive value) method of corresponding wrapper class
		int x = 99;
		String s1 = Integer.toString(x);
		
		//b)Using toString() method
		byte b = 10;
		Byte bb = (b);
		String s2 = bb.toString();
		
		//2)Using valueOf() method of class String
		//a) Using valueOf(primitive value) method of class String
		short s = 12;
		String s4 = String.valueOf(s);
		
		//b) Using valueOf(wrapper object) method of class String
		double d = 99.99;
		Double dd = d;
		String s3 = String.valueOf(dd);
	}
}
