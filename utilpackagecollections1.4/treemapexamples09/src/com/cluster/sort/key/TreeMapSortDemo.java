package com.cluster.sort.key;

import java.util.TreeMap;

public class TreeMapSortDemo {
public static void main(String[] args) {
		
		// Create a TreeMap to sort in natural order
		TreeMap customerMap1 = new TreeMap();
		customerMap1.put("Kumar", 11.11);
		customerMap1.put("Ravi", 22.22);
		customerMap1.put("Amogh", 33.33);
		customerMap1.put("Vinay", 44.44);
		customerMap1.put("Balaji", 55.55);

		System.out.println(customerMap1);

		// Create a TreeMap to sort in descending order
		TreeMap customerMap2 = new TreeMap(new MyComparator());
		customerMap2.put("Kumar", 11.11);
		customerMap2.put("Ravi", 22.22);
		customerMap2.put("Amogh", 33.33);
		customerMap2.put("Vinay", 44.44);
		customerMap2.put("Balaji", 55.55);

		System.out.println(customerMap2);
	}
}
