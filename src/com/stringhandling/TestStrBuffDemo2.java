package com.stringhandling;

public class TestStrBuffDemo2 {

	public static void main(String[] args) {

		StringBuffer sb1 = new StringBuffer();
		System.out.println(sb1.length());
		System.out.println(sb1.capacity());
		
		StringBuffer sb2 = new StringBuffer("Srikanth");
		System.out.println(sb2.capacity());// 16 8 24

		StringBuffer sb3 = new StringBuffer();
		sb3.append("Srikanth");
		System.out.println(sb3.capacity());//16
	}

}
