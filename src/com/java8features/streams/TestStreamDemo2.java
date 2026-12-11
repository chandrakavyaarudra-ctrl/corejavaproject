package com.java8features.streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class TestStreamDemo2 {

	public static void main(String[] args) {

		System.out.println("main method started");

		List<String> names = Arrays.asList("java", "react", "mysql", "Spring");
		List<String> updatedNames = names.stream().map(String::toUpperCase).collect(Collectors.toList());
		updatedNames.forEach(s -> System.out.println(s));
		System.out.println("------------------------");
		List<Double> salaries = Arrays.asList(55000.00, 45000.00, 35000.00, 20000.00);
		List<Double> updatedSalaries = salaries.stream().map(i -> i + 5000).collect(Collectors.toList());
		System.out.println(updatedSalaries);
	}

}
