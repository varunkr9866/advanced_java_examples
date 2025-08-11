package com.cluster;

import java.util.StringTokenizer;

public class StringTokenizerDemo {
		public static void main(String[] args) {
			
			String s1 = "Hi , Hello , How Are You , I am Fine , What About You";
			StringTokenizer token = new StringTokenizer(s1, ",");
			while (token.hasMoreTokens()) {
				System.out.println(token.nextToken());
			}
		}
}
