package com.cluster.iterationarray;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class ListIteratorDemo1 {
	public static void main(String[] args) {
		
		ArrayList arrayList = new ArrayList();
		arrayList.add("V");
		arrayList.add("A");
		arrayList.add("R");
		arrayList.add("U");
		arrayList.add("N");
		System.out.println(arrayList);
		
		
		ListIterator listIterator = arrayList.listIterator();
		while (listIterator.hasNext()) {
			Object object =listIterator.next();
			String string = (String)object;
			System.out.print(string);
		}
		
		System.out.println();
		while (listIterator.hasPrevious()) {
			Object object =listIterator.previous();
			String string = (String)object;
			System.out.print(string);
		}
		
		
		System.out.println();
		listIterator = arrayList.listIterator();
		while (listIterator.hasNext()) {
			Object object= listIterator.next();
			String string= (String)object;
			System.out.print(string + "P");
		}
		
		System.out.println();
		
		while (listIterator.hasPrevious()) {
			Object object = listIterator.previous();
			String string= (String)object;
			if(listIterator.equals("P")) {
			listIterator.remove();;
			}
			
		}
		System.out.println(arrayList);
	}
}
