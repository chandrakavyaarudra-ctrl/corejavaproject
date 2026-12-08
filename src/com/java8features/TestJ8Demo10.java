package com.java8features;

import java.util.function.Predicate;

public class TestJ8Demo10 {

	public static void main(String[] args) {

		String[] names = { "Virat", "Rohit", "Dhoni", "Rahul", "Siraj", "Bumrah" };
		Predicate<String> p1 = (s) -> s.contains("t");
		Predicate<String> p2 = (s) -> s.contains("h");
		Predicate<String> p3 = (s) -> s.length() > 5;
		Predicate<String> p4 = p1.and(p2).or(p3);

		for (String name : names) {
			if (p4.test(name)) {
				System.out.println(name);
			}
		}
	}

}
