package com.cluster.arrayofuserdefinedatatype;

public class Box {
	int w;
	int h;
	int d;
	public Box(int w, int h, int d) {
		this.w = w;
		this.h = h;
		this.d = d;
	}
	
	public int volume () {
		int vol;
		vol = w * h * d;
		return vol;
	}
	public String toString()
	{
		String s ="Val Of w,h & d, is " +w + h + d +"is";
		return s;
	}
}
