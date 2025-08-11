package com.cluster.sorting.comparator;

import java.util.ArrayList;
import java.util.Collections;

import com.cluster.sorting.comparator.interger.MyComperator;

public class SortingArrayByUsingComparator {
	public static void main(String[] args) {
		ArrayList array1 = new ArrayList();
		array1.add("E");
		array1.add("W");
		array1.add("D");
		array1.add("S");
		array1.add("G");
		array1.add("Q");
		array1.add("X");
		
		System.out.println("Print The Values Before Sorting "  + array1);
		
		Collections.sort(array1);
		System.out.println("Print The Values Aaftor Normal Sorting "  + array1);
		
		
		Collections.sort(array1, new MyComperator());
		System.out.println("Print The Values Aaftor Decending Sorting "  + array1);
		
	}
}
