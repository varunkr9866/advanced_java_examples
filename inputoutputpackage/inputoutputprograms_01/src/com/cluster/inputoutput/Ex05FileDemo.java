package com.cluster.inputoutput;

import java.io.File;

public class Ex05FileDemo 
{
	public static void main(String[] args) 
	{
		System.out.println("Begin The Program ");
		File f1 = new File("C:\\Workspace\\Java Workspace\\corejavaexamples\\corejava\\inputoutputpackage\\inputoutputprograms_01\\src\\Hello.txt");
		
		System.out.println("Name Of The File Is....:" + f1.getName());
		System.out.println("Path Of The File Is  :" + f1.getPath());
		System.out.println("The File Is Readable.... "+ f1.canRead());
		System.out.println("The file is Writeable.... " + f1.canWrite());
	}
}
