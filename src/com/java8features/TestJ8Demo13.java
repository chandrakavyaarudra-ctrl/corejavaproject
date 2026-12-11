package com.java8features;

import java.util.function.Supplier;

public class TestJ8Demo13 {

	public static void main(String[] args) {

		// Returns a double value with a positive sign,
		// greater than or equal to 0.0 and less than 1.0.

//		System.out.println(Math.random() * 10);
		Supplier<String> s1 = () -> {
			String otp = "";
			for (int i = 1; i <= 6; i++) {
				otp = otp + (int) (Math.random() * 10);
			}
			return otp;
		};
		System.out.println(s1.get());
	}

}
