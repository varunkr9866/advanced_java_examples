package com.cluster.sorting.comparator.interger;

import java.util.Comparator;

public class MyComperator implements Comparator
{	@Override
	public int compare(Object ob1, Object ob2) {
		Integer integer1 = (Integer)ob1;
		Integer integer2 = (Integer)ob2;
		
		return integer2.compareTo(integer1);
	}
}
