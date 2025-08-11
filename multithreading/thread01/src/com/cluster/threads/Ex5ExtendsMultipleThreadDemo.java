package com.cluster.threads;
class One extends Thread 
{
	One()
	{
		
	}
	One(String name)
	{
		super(name); // invoke super class constructor
	}
	
	public void run()
	{
		System.out.println("Inside one thread");
	}
}

class Two extends Thread
{
	Two()
	{
		
	}
	Two(String name)
	{
		super(name);
	}
	public void run()
	{
		System.out.println("Inside two thread");
	}
}
public class Ex5ExtendsMultipleThreadDemo {
	public static void main(String[] args)
	{
		System.out.println("Begin main");
		// 1 Approach 
		One t1 = new One();  // create the thread
		Two t2=  new Two();

		t1.setName("FirstThread"); // name the thread
		t2.setName("SecondThread");
		
		// 2 Approach 
		One t11 = new One("FirstThread"); // create and name the thread
		Two t22 = new Two("SecondThread");
		
		System.out.println("Child thread " + t11);
		System.out.println("Child thread " + t22);
		
		t11.start(); // start the thread
		t22.start();
		
		System.out.println("End main");
	}
}
