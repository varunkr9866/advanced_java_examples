package com.cluster.objectclass.finalize;

public class finalizeDemo {
	public static void main(String[] args) {
		
		//finalize() demo
				//create and initialize the objects
				A a1 = new A();
				A a2 = new A();
				
				
				//Use the resource
				a1.m1();
				a2.m2();
				
				//call the garbage collector
				System.gc();
				
				//dereference the objects
				a1 = null;
				a2 = null;
				
				
				//call the garbage collector after dereferencing
				System.gc();
	}

}
