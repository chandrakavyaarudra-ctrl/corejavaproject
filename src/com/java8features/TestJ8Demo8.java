package com.java8features;

interface In9 {
	void method1();

	void method2();
}
class Test1{
	
}

public class TestJ8Demo8 {

	public static void main(String[] args) {
		// Anonymous Inner class implements In8 interface

		In9 i = new In9() {
			@Override
			public void method1() {
				System.out.println("method1 called ");
			}

			@Override
			public void method2() {
				System.out.println("method2 called ");
			}
		};
		i.method1();
		i.method2();

	}

}
