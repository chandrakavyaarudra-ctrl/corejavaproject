package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo19 {
	//WAP to print Count Vowels, Consonants,numbers&spaces 

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a String");
		String str=sc.nextLine();
		char[] ch = str.toCharArray();
		int chCount=0;
		for(char c:ch) {
			if(c>='a' && c<='z') {
				chCount++;
				
			}
		}
		System.out.println("Total Character count : " + chCount);

		
	}

}
