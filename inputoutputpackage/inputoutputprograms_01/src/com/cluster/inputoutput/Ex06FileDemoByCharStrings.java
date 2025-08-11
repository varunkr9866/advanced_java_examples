package com.cluster.inputoutput;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Ex06FileDemoByCharStrings 
{
	public static void main(String[] args)// throws Exception
	{
		//Read a File And Write To Console Using Character Stream 
		System.out.println("Begin Main ");
		FileReader reader =null;
		int x = 0;
		try 
		{
			reader = new FileReader("C:\\Workspace\\Java Workspace\\corejavaexamples\\corejava\\inputoutputpackage\\inputoutputprograms_01\\src\\Hello.txt");
			do
			{
				x = reader.read();
				System.out.print((char) x);
			}
			while (x != -1);
		} 
		catch (FileNotFoundException  e) 
		{
			System.out.println("Inside The Catch FileNotFoundException ");
			//FileNotFoundException e
		}
		catch (IOException e) 
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
