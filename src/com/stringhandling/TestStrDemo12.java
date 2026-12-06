package com.stringhandling;

public class TestStrDemo12 {

	public static void main(String[] args) {

		String str1="";
		String str2="";
		String str3=null;
		String str4="null";
		System.out.println(str1.isEmpty());//false
		System.out.println(str2.isEmpty());//true
		
//		System.out.println(str3.isEmpty());//NPE
		System.out.println(str4.isEmpty());//false
		System.out.println("-----------------");
		
		//Returns true if the string is empty or contains only white space code points,
		//otherwise false.
		System.out.println(str1.isBlank());//true
		System.out.println(str2.isBlank());//true
		
		
	}

}
