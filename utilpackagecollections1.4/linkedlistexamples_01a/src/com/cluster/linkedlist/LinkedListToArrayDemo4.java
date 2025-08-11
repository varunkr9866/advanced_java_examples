package com.cluster.linkedlist;

import java.util.LinkedList;

public class LinkedListToArrayDemo4 {
	public static void main(String[] args) {
		// Create a LinkedList
		LinkedList list = new LinkedList();

		// Add elements to the LinkedList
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
