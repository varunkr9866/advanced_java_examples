package com.cluster.sorting.comparator.interger;

import java.util.ArrayList;
import java.util.Collections;

public class SortingComparatorInterger {

	public static void main(String[] args) {
		ArrayList list1 = new ArrayList();
		list1.add(100);
		list1.add(200);
		list1.add(300);
		list1.add(400);
		list1.add(500);
		list1.add(600);
		
		System.out.println("Values Before Sorting The Array Is :" +list1);
		
		Collections.sort(list1);
		System.out.println("Values Of The Array After Norml Sorting Is :"  +list1);
		
		Collections.sort(list1, new MyComperator());
		System.out.println("Print The Values Aaftor Decending Sorting "  + list1);
		
	}

}
