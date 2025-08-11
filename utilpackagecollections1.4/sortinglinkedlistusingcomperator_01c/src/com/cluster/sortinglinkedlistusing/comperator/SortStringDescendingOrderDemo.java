package com.cluster.sortinglinkedlistusing.comperator;

import java.util.Collections;
import java.util.LinkedList;

public class SortStringDescendingOrderDemo {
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

		System.out.println("Values in LinkedList before sort" + list);

		// sorting in natural order
		// this sort() calls the compareTo() of the element in the list 
		Collections.sort(list);
		System.out.println("Values in LinkedList after natural sort" + list);

		
		// sorting in descending order 
		// this overloaded sort() calls the compare() of the Comparator interface
		Collections.sort(list, new MyComparator());
		System.out.println("Values in LinkedList after sorting using Comparator" + list);

	}
}
