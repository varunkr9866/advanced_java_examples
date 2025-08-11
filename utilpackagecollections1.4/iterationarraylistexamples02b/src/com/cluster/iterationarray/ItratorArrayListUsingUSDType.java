package com.cluster.iterationarray;

import java.util.ArrayList;
import java.util.Iterator;

public class ItratorArrayListUsingUSDType {

	public static void main(String[] args) {
		Employee employee1 = new Employee();
		employee1.setEmployeeId(111);
		employee1.setName("Raj");
		employee1.setEmail("Raj@123");
		employee1.setPhone("9301198302");
		
		Employee employee2 = new Employee();
		employee2.setEmployeeId(222);
		employee2.setName("Rajini");
		employee2.setEmail("Rajini@123");
		employee2.setPhone("6301198303");
		
		Employee employee3 = new Employee();
		employee3.setEmployeeId(333);
		employee3.setName("Rani");
		employee3.setEmail("Rani@123");
		employee3.setPhone("6301198304");
		
		
		
		//Decalring Arrays
		ArrayList arrayList = new ArrayList();
		arrayList.add(employee1);
		arrayList.add(employee2);	
		arrayList.add(employee3);
		
		
//		System.out.println(arrayList);    //It Will Print Adress
		
		//Calling A Method In Employee UserDefinedDataType(USDtype)
		 Iterator iterator = arrayList.iterator();
		while (iterator.hasNext()) {
			Object object =iterator.next();
			Employee employee = (Employee)object;
			System.out.println(employee.getEmployeeId());
			System.out.println(employee.getName());
			System.out.println(employee.getEmail());
			System.out.println(employee.getPhone());
			
			
			System.out.println();
			
		}
	}

}
