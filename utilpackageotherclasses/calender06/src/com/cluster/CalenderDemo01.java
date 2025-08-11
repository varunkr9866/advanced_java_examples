package com.cluster;

import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

public class CalenderDemo01 {
		public static void main(String[] args) {
			
			Calendar cal = Calendar.getInstance();
			System.out.println("calendar: " +cal);
			
			Date date = cal.getTime();
			System.out.println(date);
			
			System.out.println();
			
			GregorianCalendar gcall = new GregorianCalendar();
			System.out.println(gcall);
			
			Date date2 = gcall.getTime();
			TimeZone tz1 = gcall.getTimeZone();
			System.out.println(date2);
			System.out.println(tz1);
			
			System.out.println();
			
			GregorianCalendar gc2 = new GregorianCalendar(1990,1,28,13,24,56);
			System.out.println("Gregorian Calendar2 : " + gc2);
			
			java.util.Date date4 = gc2.getTime();
			System.out.println("Converting calendar to util date: " + date4);
		}
}
