package com.cluster.treeset;

import java.util.Iterator;
import java.util.TreeSet;

public class TreeSetIterationDemo2 {
public static void main(String[] args) {
		
		TreeSet set = new TreeSet();
		set.add(52);
		set.add(36);
		set.add(74);
		set.add(42);
		set.add(24);
		set.add(86);
		set.add(11);
		
		System.out.println("Value store in treeset: " + set);
		
		// get an iterator
		System.out.print("Contents of TreeSet using iterator: ");
	    Iterator itr = set.iterator();
	    while(itr.hasNext()) 
	    {
	      Object e = itr.next();
	      Integer x = (Integer) e;
	      System.out.print(x + " ");
	    }

	}

}
