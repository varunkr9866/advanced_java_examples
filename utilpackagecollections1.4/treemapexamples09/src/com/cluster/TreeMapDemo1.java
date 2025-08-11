package com.cluster;

import java.util.TreeMap;

public class TreeMapDemo1 {
	public static void main(String[] args) {
		// Create a TreeMap
		TreeMap map = new TreeMap();

		// Add key/value to the TreeMap
		//TreeMap stores keys in sorted order
		map.put(103, "CCC");
		map.put(105, "EEE");
		map.put(102, "BBB");
		map.put(101, "AAA");
		map.put(104, "DDD");
		
		System.out.println(map);

	}
}
