package com.cluster.sort.employee;

import java.util.Comparator;

public class EmployeeIdComparator implements Comparator<Employee> {
	public int compare(Employee emp1, Employee emp2) {
		
			int a = emp1.getEmployeeId();
			int b = emp2.getEmployeeId();
			
			Integer x = a;
			Integer y = b;
			
			// compare first object with second object to sort in ascending order
			return x.compareTo(y);
			
		/*	// compare second object with first object to sort in descending order
			return y.compareTo(x);
		*/	
	}
}
