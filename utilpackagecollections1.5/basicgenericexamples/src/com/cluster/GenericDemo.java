package com.cluster;

class Hai<T> {
	T ob;
	
	void m1(T t) {
		ob = t;
	}
	
	T m2() {
		return ob;
	}
}

public class GenericDemo {

	public static void main(String[] args) {
		
		
		Hai<String> hai = null;
		hai = new Hai();
		hai.m1("Raj");
		hai.m1("0");
		
		String s =hai.m2();
		System.out.println(hai.m2());
		
		Hai<Integer> h2 = new Hai();
		h2.m1(1993);
		
		Hai h3 = new Hai();  //Raw Genetic
	}
}
