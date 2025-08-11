package com.cluster.objectclass.tostring;

import com.cluster.objectclass.getclass.Box;

public class Demo {

		public static void main(String[] args) {
			//overriding  toString() demo
			Box b1 = new Box(1,2,3);
			Box b2 = new Box(5,5,5);
			System.out.println(b1); // toString will be invoked implicitly
			System.out.println(b1.toString());
			System.out.println(b2); // toString will be invoked implicitly
			System.out.println(b2.toString());
		}
}
