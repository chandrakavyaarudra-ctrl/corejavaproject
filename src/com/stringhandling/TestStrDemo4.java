package com.stringhandling;

public class TestStrDemo4 {

	public static void main(String[] args) {

		String[] names = { "Dhoni", "Virat", "Rohit", "Rahul", "Abhishek" };
		for (String name : names) {
			if (name.toLowerCase().startsWith("r")) {
				System.out.println(name);
			}

		}

	}
}
