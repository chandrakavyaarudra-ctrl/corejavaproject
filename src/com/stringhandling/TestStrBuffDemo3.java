package com.stringhandling;

public class TestStrBuffDemo3 {

	public static void main(String[] args) {

		StringBuffer sb1 = new StringBuffer();
		System.out.println(sb1.capacity());
		
		StringBuffer sb2 = new StringBuffer("Java");
		System.out.println(sb2.capacity());// 20
		
		
		StringBuffer sb3 = new StringBuffer();
		sb3.append("java");
		System.out.println(sb3.capacity());
		
		StringBuffer sb4 = new StringBuffer("Java");//20
		sb3.append("SrikanthSrikanth");
		System.out.println(sb4.capacity());
		StringBuffer sb5=new StringBuffer();
		sb5.ensureCapacity(10);
		System.out.println(sb5.capacity());//16

	}

}
