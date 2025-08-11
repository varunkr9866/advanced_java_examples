package com.cluster.sorting;

import java.util.Collections;
import java.util.LinkedList;

public class SortIntegerDemo {
	public static void main(String[] args) {
		
		LinkedList list = new LinkedList();

		list.add(102);
		list.add(104);
		list.add(101);
		list.add(105);
		list.add(103);
		
		System.out.println("Values in LinkedList before sort"+list);
		
		// use sort() of class Collections for sorting
		Collections.sort(list);
		System.out.println("Values in LinkedList after sort"+list);

	}
}
