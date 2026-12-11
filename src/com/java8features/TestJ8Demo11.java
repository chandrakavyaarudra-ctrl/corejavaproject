package com.java8features;

import java.util.Date;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class TestJ8Demo11 {

	public static void main(String[] args) {

		System.out.println("main method started");
		Supplier<Date> s2 = () -> {
			return new Date();
		};
		
		Supplier<String> s1=()->{
			String s= new String("Java8 is simple");
					return s;
		};
		
		System.out.println(s1.get());
		Consumer<Integer> c2 = (i) -> {
			System.out.println(i * i * i);
		};
		c2.accept(10);

		Consumer<String> c1 = (s) -> {
			System.out.println("Welcome to java8 : mr" + s);
			System.out.println(s.toUpperCase());
		};
		c1.accept("KAvya");
	}

}
