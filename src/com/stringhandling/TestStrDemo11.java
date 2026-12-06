package com.stringhandling;

public class TestStrDemo11 {

	
	//WAP to find the duplicate elements from a given String
	public static void main(String[] args) {

		String str = "Java";
		System.out.println(str.indexOf('J'));
		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);
			if (str.indexOf(ch) != str.lastIndexOf(ch) && str.indexOf(ch) == i) {
				System.out.println(ch);

			}
		}
	}

}
