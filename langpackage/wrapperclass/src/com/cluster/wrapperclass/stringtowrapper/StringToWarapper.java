package com.cluster.wrapperclass.stringtowrapper;

public class StringToWarapper {
	public static void main(String[] args) {
		// Program to convert String to Wrapper

		String s1 = "999";
		
		// using constructor
		Integer y = Integer.valueOf(s1);

		// Using valueOf(String) method of corresponding wrapper class
		Integer x = Integer.valueOf(s1);
	}

}
