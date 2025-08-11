package com.cluster;

import java.util.Locale;

public class LocaleDemo01 {
		public static void main(String[] args) {

			// creating a US locale
			Locale locUS = Locale.US;
		
			
			// creating a France locale
			Locale locFR = Locale.FRANCE;
		
			
			
			
			
			System.out.println("Language code & Country Code: " + locUS);
			System.out.println("Language used: " + locUS.getDisplayLanguage());
			System.out.println("Country: " + locUS.getDisplayCountry());
			
			System.out.println("Language code & Country Code: " + locFR);
			System.out.println("Language used: " + locFR.getDisplayLanguage());
			System.out.println("Country: " + locFR.getDisplayCountry());
			
//			System.out.println("Language code & Country Code: " + locIN);
//			System.out.println("Language used: " + locIN.getDisplayLanguage());
//			System.out.println("Country: " + locIN.getDisplayCountry());
//				

		}
}
