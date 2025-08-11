package com.cluster.iterationarray;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListDissimilarDataIterationDemo4 {
	public static void main(String[] args) {

		// adding disimilar elements into ArrayList
		ArrayList listBalance = new ArrayList();
		listBalance.add("6000");
		listBalance.add(100);
		listBalance.add(1000.555);
		
		System.out.println("ArrayList : The Account Balances are " + listBalance);

		// iterating through dissimilar elements in ArrayList
		Iterator itr = listBalance.iterator();
		while (itr.hasNext()) {
			Object e = (Object) itr.next();
			if (e instanceof String) {
				String str = e.toString();
				System.out.println("Value of String is :" + str);
			} else if (e instanceof Integer) {
				Integer i = (Integer) e;
				System.out.println("Value of Integer is :" + i);
			} else if (e instanceof Double) {
				Double d = (Double) e;
				System.out.println("Value of Double is :" + d);
			} 
		}

	}
}
