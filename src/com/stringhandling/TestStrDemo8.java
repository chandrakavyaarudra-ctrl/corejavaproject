package com.stringhandling;

public class TestStrDemo8 {

	public static void main(String[] args) {

		TestStrDemo8 t1=new TestStrDemo8();
		
		int a= 0x27716f4;
		System.out.println(t1);//27716f4
		System.out.println(t1.hashCode());//41359092
		
		String s = new String("AB");
		System.out.println(s);
		System.out.println(s.hashCode());
	}

}
