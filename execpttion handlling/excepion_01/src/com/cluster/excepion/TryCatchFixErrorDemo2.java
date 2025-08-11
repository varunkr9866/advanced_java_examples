package com.cluster.excepion;

public class TryCatchFixErrorDemo2 {

	public static void main(String[] args) {
		System.out.println("Begin Main");
		int a[] = {2,34,44,6};
		try {
			a[5] = 445;
		} catch (ArrayIndexOutOfBoundsException e) {
//			e.printStackTrace();
			System.out.println(e.getMessage());
			System.out.println("Give Valid Inputs");
		}
		
	}

}
