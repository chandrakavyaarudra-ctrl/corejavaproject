package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo18 {
//WAP to print the max occurrences of a given number
	// input :java
	// output : a
	// input : abbccc
	// output : c
	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String :");
		String str = sc.next();// abbccc-->c

		int[] arr = new int[127];// 0 0 0 0 0......0 0 0

		for (int i = 0; i < str.length(); i++) {
			arr[str.charAt(i)] = arr[str.charAt(i)] + 1;
		}

		int max = 1;
		char maxChar = ' ';
		for (int i = 0; i < str.length(); i++) {
			if (arr[str.charAt(i)] > max) {
				max = arr[str.charAt(i)];
				maxChar = str.charAt(i);
			}
		}
		System.out.println("Max Occurence char is : " + maxChar);

	}

}
