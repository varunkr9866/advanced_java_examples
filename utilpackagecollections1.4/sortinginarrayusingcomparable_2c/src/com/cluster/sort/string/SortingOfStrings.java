package com.cluster.sort.string;

import java.util.ArrayList;
import java.util.Collections;

public class SortingOfStrings {

	public static void main(String[] args) {	
		ArrayList arrayList = new ArrayList();
		arrayList.add("w");
		arrayList.add("z");
		arrayList.add("k");
		arrayList.add("d");
		arrayList.add("r");
		arrayList.add("y");
		
//		arrayList.add(22);    //We Cannot Use The Null And Other Type Of data While Sorting
//		arrayList.add(null);
		
		Collections.sort(arrayList);
		System.out.println("AfterSorting Order Is:" + arrayList);
	}

}
