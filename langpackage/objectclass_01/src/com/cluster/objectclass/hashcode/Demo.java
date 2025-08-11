package com.cluster.objectclass.hashcode;

public class Demo {
	public static void main(String[] args) {
		// overriding hashcode()
		Hello h1 = new Hello(1,2);
	//	Hello h2 = new Hello(5,5);
		System.out.println(h1);
		System.out.println(h1.hashCode());
		//System.out.println(h2.hashCode());
	}
}
