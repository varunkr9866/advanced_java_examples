package com.cluster;

import java.util.ArrayList;
import java.util.List;

public class Demo03 {
	public static void main(String[] args) {

		List<String> list = new ArrayList<>();

		list.add("cluster");
		list.add("99");
		list.add("999");

		for (String x : list) {
			System.out.println(x);
		}
	}
}
