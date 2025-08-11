package com.cluster;
class Sample<T,V>{
	T obj1;
	V obj2;
	public Sample(T obj1, V obj2) {
		super();
		this.obj1 = obj1;
		this.obj2 = obj2;
	}
	public T getObj1() {
		return obj1;
	}
	public V getObj2() {
		return obj2;
	}
	
}
public class GenaticDemo2 {
		public static void main(String[] args) {
			Sample<String,Integer> s1 = new Sample("Varun", 34);
			String sr1 =s1.getObj1();
			Integer it1 = s1.getObj2();
			
			System.out.println("Value Of s is  "+sr1 + "\n Value Of integer Is " +it1);
			
			Sample s2 = new Sample("String",23);
			String sr2 = (String) s2.getObj1();
			Integer it2 = (Integer)s2.getObj2();
			System.out.println("Value Of s is  "+sr2 + "\n Value Of integer Is " +it2);

		}
}
