package com.cluster.inputoutput;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Ex08ReadAndWriteDemo {
	public static void main(String[] args) throws Exception
	{
		FileInputStream fin = null;
		FileOutputStream fout = null;
		int x = 0;
		int y = 0;
		try
		{
			fin = new FileInputStream("C:\\Workspace\\Java Workspace\\corejavaexamples\\corejava\\inputoutputpackage\\inputoutputprograms_01\\src\\Hello.txt");
			fout = new FileOutputStream("C:\\Workspace\\Java Workspace\\corejavaexamples\\corejava\\inputoutputpackage\\inputoutputprograms_01\\src\\Google.txt");
			do {
				x = fin.read();
				fout.write(x);
//				System.out.print((char) x);
				
			} while (x != -1);
		}
		finally
		{
			fin.close();
			fout.close();
		}
	}
}
