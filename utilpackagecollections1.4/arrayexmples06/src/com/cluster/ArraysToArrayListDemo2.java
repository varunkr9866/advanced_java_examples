package com.cluster;

import java.util.Arrays;
import java.util.List;

public class ArraysToArrayListDemo2 {
public static void main(String[] args) {
		

		Integer ia[] = new Integer[5];
		ia[0] = 102;
		ia[1] = 104;
		ia[2] = 103;
		ia[3] = 100;
		ia[4] = 101;
		
		// asList() converts array to ArrayList
		List list = Arrays.asList(ia);
		System.out.println("Value in list" + list);

	}
}
