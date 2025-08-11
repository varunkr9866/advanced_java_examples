package com.cluster;

import java.util.ArrayList;

public class Demo04 {
	public static void main(String[] args) {

		ArrayList<Object> list = new ArrayList<Object>();

		list.add("cluster");
		list.add(99);
		list.add(99.99);

		for (Object x : list) {
			System.out.println(x);
		}

	}
}
