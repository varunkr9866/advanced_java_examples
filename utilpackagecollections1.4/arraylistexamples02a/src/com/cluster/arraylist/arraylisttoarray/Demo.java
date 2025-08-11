package com.cluster.arraylist.arraylisttoarray;

import java.util.ArrayList;

public class Demo {
	public static void main(String[] args) {
		// Create an array list
		ArrayList list = new ArrayList();

		// Add elements to the array list
		list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);

		System.out.println("Contents of al: " + list);

		// get array
		Object a[] = list.toArray();

		// visit the elements of the array
		for (int i = 0; i < a.length; i++) {
			Object e = a[i];
			Integer x = (Integer)e ;
			System.out.println("int value is : " + x);
		}
		
	}
}
