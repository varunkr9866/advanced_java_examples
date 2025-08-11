package com.cluster.bulkoperations;

import java.util.ArrayList;

public class BulklOperationsDemo2 {
	public static void main(String[] args) {
		ArrayList list1 = new ArrayList();
	
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		list1.add(50);
		System.out.println("Values Of Arrays  in 1st ArrayAre :" +list1);
		
		ArrayList list2 = new ArrayList();
		list2.add(100);
		list2.add(200);
		list2.add(300);
		list2.add(400);
		list2.add(500);
		System.out.println("values Of 2nd Arrays Are :" +list2);
		list2.add(2,list1);
		System.out.println("values Of Arrays Are :" +list1);
		System.out.println("values Of Arrays Are :" +list2);
		
		System.out.println(list1.clone());
		System.out.println(list2.clone());
	}
}
