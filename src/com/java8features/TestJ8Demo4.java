package com.java8features;

interface In4{
	void hello();
	
}

public class TestJ8Demo4 {

	public static void main(String[] args) {

		In4 i =() -> System.out.println("Hello Guys, Java 8 is more more simple than java");
		i.hello();
	}

}
