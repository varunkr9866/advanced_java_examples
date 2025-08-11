package com.cluster.wrapperclass.primitivetowrapper;

public class PrimitiveToWrapper {
	public static void main(String[] args) {
		// Program to convert primitive to wrapper objects

		// 1)By using constructor
		// 2) By using valueOf(primitive type) method

		// to convert int to wrapper object
		int i = 10;
		Integer x = i;
		Integer p = Integer.valueOf(i);
		System.out.println(i);
		System.out.println(x);
		System.out.println(p);

		// to convert double to wrapper object
		double d = 99.99;
		Double y = d;
		Double q = Double.valueOf(d);
		System.out.println(d);
		System.out.println(y);
		System.out.println(q);

		// to convert boolean to wrapper object
		boolean b = true;
		Boolean z = b;
		Boolean r = Boolean.valueOf(b);
		System.out.println(b);
		System.out.println(z);
		System.out.println(r);

	}
}
