package com.cluster.searchininlikedlist;

import java.util.LinkedList;

public class SearchStringDemo1 {
	public static void main(String[] args) {

		// create a LinkedList
		LinkedList list = new LinkedList();

		// adding elements or values to the LinkedList
		list.add("C");
		list.add("A");
		list.add("E");
		list.add("B");
		list.add("D");
		list.add("F");

		System.out.println("Vaues present in LinkedList" + list);

		if (list.contains("B")) {
			System.out.println("Value is present");
		} else {
			System.out.println("Value is not present");
		}
	}
}
