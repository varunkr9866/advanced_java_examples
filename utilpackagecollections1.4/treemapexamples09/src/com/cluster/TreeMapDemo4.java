package com.cluster;

import java.util.SortedMap;
import java.util.TreeMap;

public class TreeMapDemo4 {
	public static void main(String[] args) {
		TreeMap map = new TreeMap();
		
		map.put(20 ,"BBB");
		map.put(50 ,"EEE");
		map.put(10 ,"AAA");
		map.put(60 ,"FFF");
		map.put(30 ,"CCC");
		map.put(40 ,"DDD");
		map.put(70 ,"GGG");
		map.put(90 ,"III");
		map.put(80 ,"HHH");
		
		System.out.println("Value of first key: " + map.firstKey());
		System.out.println("Value of last key: " + map.lastKey());
		
		// gives key/value from first to 50 and excludes 50
		SortedMap hm = map.headMap(50);
		System.out.println("Values of headMap: " + hm);
		
		// gives key/value from 30  to last and includes 30
		SortedMap tm = map.tailMap(30);
		System.out.println("Values of tailMap: " + tm);
		
		// gives key/value including start range 30 till end range excluding 70
		SortedMap sm = map.subMap(30, 70);
		System.out.println("Values of subMap: " + sm);

	}
}
