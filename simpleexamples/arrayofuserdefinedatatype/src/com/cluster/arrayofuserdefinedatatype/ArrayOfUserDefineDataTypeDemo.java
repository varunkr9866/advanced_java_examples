package com.cluster.arrayofuserdefinedatatype;

public class ArrayOfUserDefineDataTypeDemo {

	public static void main(String[] args) {
		Box []z;
		z = new Box[5];
		
		Box b = new Box(0,0,0); 
		Box b1 = new Box(1,1,1); 
		Box b2 = new Box(2,2,2); 
		
		z[0] =b;
		z[1] = b1;
		z[2] = b2;
		z[3] = new Box(3,3,3);
		z[4] = new Box(4,4,4);
		
		for(int i =0; i<z.length ;i++) {
			System.out.print("Value in " + i + "index  is " + z[i]);
			System.out.println( z[i].volume() );
		}
		
	}

}
