package com.cluster;

import java.text.NumberFormat;
import java.util.Locale;

public class NumberInternationalizationDemo {
	static void printNumber(Locale locale){   
		 double dbl=123456.78;   
		 NumberFormat formatter =NumberFormat.getNumberInstance(locale);   
		 String number=formatter.format(dbl);   
		 System.out.println(number+" for the locale "+locale);   
		}   
		  
		public static void main(String[] args) {   
//			printNumber(new Locale("kn", "IN"));
		    printNumber(Locale.UK);   
		    printNumber(Locale.US);   
		    printNumber(Locale.JAPAN);   
		    printNumber(Locale.FRANCE);   
		}   
}
