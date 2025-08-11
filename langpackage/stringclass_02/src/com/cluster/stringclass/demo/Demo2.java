package com.cluster.stringclass.demo;

public class Demo2 {
	public static void main(String[] args) {
		
		String s1 = new String("Hello");
		String s2 = new String("Hello");
		String s3 ="Hello";
		
		char c = s1.charAt(2);
		System.out.println("Valur Of char At Index 3rd is :" + c );
		
		int t = s2.compareToIgnoreCase(s1);
		System.out.println("Output Of Comparing The Two Input :" + t );
		
		int l = s3.length();
		System.out.println("Valur Of Length Of s3 is :" + l );
		
	}
}
