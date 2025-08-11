package com.cluster.bulkoperations;

import java.util.ArrayList;

public class BulklOperationsDemo3 
{
	public static void main(String[] args) {
		
	
		ArrayList list1 = new ArrayList();
		list1.add(100);
		list1.add(20);
		list1.add(300);
		list1.add(40);
		list1.add(500);
		System.out.println("Values Of Arrays  in 1st ArrayAre :" +list1);
		
		ArrayList list2 = new ArrayList();
		list2.add(100);
		list2.add(200);
		list2.add(300);
		list2.add(400);
		list2.add(500);
		System.out.println("Values Of Arrays  in 1st ArrayAre :" +list2);
		boolean b =list1.contains(10);
		boolean b1 = list1.containsAll(list2);
		System.out.println(b);
		System.out.println(b1);
		boolean b2 = list1.removeAll(list2);
		System.out.println(b2);
		System.out.println(list1);
		System.out.println(list2);
		
		
		
	}
}
