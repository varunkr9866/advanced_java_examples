package com.cluster.sort.string;

import java.util.ArrayList;
import java.util.Collections;

public class SortingOfIntegerDemo {
	public static void main(String[] args) {
		ArrayList arrayList= new ArrayList();
		
		arrayList.add(155);
		arrayList.add(145);
		arrayList.add(555);
		arrayList.add(355);
		arrayList.add(655);
		
		System.out.println(arrayList);
		
		Collections.sort(arrayList);
		System.out.println(arrayList);
		
		
	}	
}
