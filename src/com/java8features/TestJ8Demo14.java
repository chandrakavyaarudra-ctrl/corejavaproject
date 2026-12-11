package com.java8features;

import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.IntPredicate;

public class TestJ8Demo14 {

	public static void main(String[] args) {

		BiPredicate<Integer, Integer> bp = (i1, i2) -> i1 * i2 % 2 == 0;
		System.out.println(bp.test(9, 10));

		IntPredicate bp1 = (i) -> i % 2 == 0;
		System.out.println(bp1.test(9));
		System.out.println("---------------------");
		BiFunction<String,String,Integer> biF=(s1,s2) -> {
			int i=s1.length()+s2.length();
			return i;
		};
		System.out.println(biF.apply("Kavya","Java"));
	}

}
