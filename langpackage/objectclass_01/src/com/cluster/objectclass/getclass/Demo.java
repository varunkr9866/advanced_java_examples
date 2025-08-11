package com.cluster.objectclass.getclass;

public class Demo {
	public static void main(String[] args) {
		// getClass() method is a final method which
		// returns the class of the object
		
		Box b = new Box(1,2,3);
		Test t = new Test(5,5);
		Class c1 = b.getClass();
		Class c2 = t.getClass();
		System.out.println("Class of b is " + c1);
		System.out.println("Class of t is " + c2);

	}
}
