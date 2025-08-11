package com.cluster.bulkoperations;

import java.util.ArrayList;

public class BulklOperationsDemo1 {
	public static void main(String[] args) {
		ArrayList list1 = new ArrayList();
		
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.add(40);
		list1.add(50);
		System.out.println("values Of Arrays Are :" +list1);
		ArrayList list2 = new ArrayList();
		list1.add(100);
		list1.add(200);
		list1.add(300);
		list1.add(400);
		list1.add(500);
		list2.addAll(list1);
		System.out.println("values Of Arrays Are :" +list2);
		

		
	}
}
