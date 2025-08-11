package com.cluster;

import java.util.Locale;

public class LocaleDemo2 {
	public static void main(String[] args) {

		// get  all locales
		Locale[] loc = Locale.getAvailableLocales();
		
		// get all ISO standard 2 letter country code 
		String[] locStrings1 = Locale.getISOCountries();
		
		// get all ISO standard 2 letter language code
	 String[] locStrings2 = Locale.getISOLanguages();

		int i = 0;
		while (i < loc.length) {
			System.out.println( loc[i]);
			i++;
		}

	}

}
