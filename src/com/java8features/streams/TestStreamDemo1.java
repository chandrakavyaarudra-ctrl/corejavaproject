package com.java8features.streams;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class TestStreamDemo1 {

	public static void main(String[] args) {

		List<String> li = new ArrayList<>();
		li.add("Rohit");
		li.add("Kavya");
		li.add("Sam");
		li.add("Hema");
		li.add("Murali");
		li.add("Lakshmi");

		List<String> li1 = li.stream().filter(a -> a.contains("m")).collect(Collectors.toList());
		System.out.println(li1);
		for (String s : li) {
			if (s.startsWith("R")) {
				System.out.println(s);
			}
		}
	}

}
