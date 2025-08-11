package com.cluster.sorting;

import java.util.Collections;
import java.util.LinkedList;

public class SortingStringDemo {
	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();

		list.add("C");
		list.add("A");
		list.add("E");
		list.add("B");
		list.add("D");
		list.add("F");
		list.add("H");
		list.add("G");
		
		// while sorting LinkedList cannot contain dissimilar data or null value
	//	list.add(new Integer(10));
	//	list.add(null);
		
		System.out.println("Values in LinkedList before sort"+list);
		
		// use sort() of class Collections for sorting
		Collections.sort(list);
		System.out.println("Values in LinkedList after sort"+list);
				
	}
}
