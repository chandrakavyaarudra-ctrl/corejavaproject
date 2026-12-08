package com.java8features;

import java.util.Scanner;
import java.util.function.Predicate;

public class TestJ8Demo9 {

	public static void main(String[] args) {

		Predicate<Float> p6 = (h) -> h > 5.6F;
		System.out.println(p6.negate().test(6.2F));

		Predicate<Integer> p1 = (t) -> t % 2 == 0;
		System.out.println(p1.test(100));
		System.out.println(p1.test(9));
		Predicate<String> p2 = (s) -> s.length() <= 35;
		Predicate<String> p3 = (s) -> s.contains("@gmail.com");
		Predicate<String> p4 = (s) -> s.contains("Vcube");
		Predicate<String> p5 = p2.and(p3).and(p4);

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a String ");
		String str = sc.nextLine();
		if (p2.test(str)) {
			System.out.println("Your name is valid !!");

		} else {
			System.out.println("Your name is more than 15 characters, can you short your name!!");
		}

	}

}
