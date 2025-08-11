package com.cluster.inputoutput;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Ex01BufferedDemo {

	private static final Exception NumberFormatException = null;

	public static void main(String[] args) {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Please Give Two Values For Adding :");
		
		try {
			int sum = 0;
			String s1 = br.readLine();
			int x = Integer.parseInt(s1);
			String s2 = br.readLine();
			int y = Integer.parseInt(s2);
			sum = x + y;
			System.out.println("Sum Of Two Numbers Is :" + sum);
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		catch (NumberFormatException e) {
			e.printStackTrace();
		}
		finally {
			try {
				br.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

}
