package com.cluster;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetIterationDemo3 {
public static void main(String[] args) {
		
		HashSet set = new HashSet();
		set.add(52);
		set.add(36);
		set.add(74);
		set.add(42);
		set.add(24);
		set.add(86);
		set.add(11);
		System.out.println("Value store in HashSet: " + set);
		// get an iterator
		System.out.print("Contents of HashSet using iterator: ");
	    Iterator itr = set.iterator();
	    while(itr.hasNext()) 
	    {
	      Object e = itr.next();
	      Integer x = (Integer) e;
	      System.out.print(x + " ");
	    }

	}

}
