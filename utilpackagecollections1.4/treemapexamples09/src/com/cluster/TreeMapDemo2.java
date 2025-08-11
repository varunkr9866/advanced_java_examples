package com.cluster;

import java.util.TreeMap;

public class TreeMapDemo2 {
	public static void main(String[] args) {
		// Create a TreeMap
		TreeMap customerMap = new TreeMap();

		// Add key/value to the TreeMap
		//TreeMap stores keys in sorted order
		customerMap.put("Kumar", 11.11);
		customerMap.put("Ravi", 22.22);
		customerMap.put("Amogh", 33.33);
		customerMap.put("Vinay", 44.44);
		customerMap.put("Balaji", 55.55);

		System.out.println(customerMap);
	}
}
