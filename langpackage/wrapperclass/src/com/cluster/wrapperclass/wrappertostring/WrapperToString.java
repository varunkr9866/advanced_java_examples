package com.cluster.wrapperclass.wrappertostring;

public class WrapperToString {
	public static void main(String[] args) {
		// Program to convert wrapper to String
		
		int x = 99;
		Integer i = x;
		//1)using toString() method
		String s1 = i.toString();
		// 2) Using toString(wrapper object) method in the corresponding wrapper class
		String s2 = Integer.toString(i);
		

		//3)Using valueOf(wrapper object) method of class String
		double d = 99.99;
		Double dd = (d);
		String s3 = String.valueOf(dd);
	}
}
