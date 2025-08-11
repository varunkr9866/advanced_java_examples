package com.cluster.threads;

import java.util.Iterator;

public class Ex01threadsDemo {
		public static void main(String[] args) {
			System.out.println("Begin Main");
			Thread t = Thread.currentThread();
			System.out.println("Current Tread Is" +t);
			
			t.setName("Cluster Thread");//Change Name
			System.out.println("Current Tread Is" +t);

			t.setPriority(2);
			System.out.println("Priority Thread Is" +t.getPriority());
			try {
				for (int i = 0; i < 10; i++) {
				System.out.println("Value Of i Is" + i);
				
				Thread.sleep(1000);//current Thread To Sleep
			}
			}
			catch(Exception e) {
				System.out.println("Exception");
				}
			
			
			
			System.out.println("End Main");
		}
	
}
