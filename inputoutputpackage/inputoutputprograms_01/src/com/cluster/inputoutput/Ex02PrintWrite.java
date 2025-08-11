package com.cluster.inputoutput;

import java.io.PrintWriter;

public class Ex02PrintWrite {
	public static void main(String[] args) {

	PrintWriter writer = new PrintWriter(System.out, true);
	int x =223;
	String s = "Wow";
	double d = 444.5;
	writer.println(x);
	writer.println(s);
	writer.println(d);
	}
}