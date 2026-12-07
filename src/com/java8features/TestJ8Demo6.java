package com.java8features;
@FunctionalInterface
interface In7{
	void method1();
}
@FunctionalInterface
interface In8 extends In7{
	
}


public class TestJ8Demo6 {

	public static void main(String[] args) {

		In8 i = () -> System.out.println("Good day!!");
		i.method1();
	}

}
