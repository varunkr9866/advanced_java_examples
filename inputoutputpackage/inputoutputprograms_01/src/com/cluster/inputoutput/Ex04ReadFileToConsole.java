package com.cluster.inputoutput;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class Ex04ReadFileToConsole 
{
			//Program to Read a File Byte Stream 
	public static void main(String[] args) 
	{
		System.out.println("Begin Main ");
		FileInputStream fin =null;
		int x = 0;
		try 
		{
			fin = new FileInputStream("C:\\Workspace\\Java Workspace\\corejavaexamples\\corejava\\inputoutputpackage\\inputoutputprograms_01\\src\\Hello.txt");
			do {
				//read() will Read File By char by char
				x = fin.read();
					if (x != -1) 
					{
						char chr = (char)x;
						System.out.print(chr);
					}
			} while (x != -1);
		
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
		finally 
		{
			try 
			{
				fin.close();
			}
			catch (IOException e)
			{
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		System.out.println("End Main...");
	}
}
