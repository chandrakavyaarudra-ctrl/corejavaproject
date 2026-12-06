package com.stringhandling;

import java.util.Scanner;

public class TestStrDemo5 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your username : ");
		String username = sc.next();
		System.out.println("Enter your password");
		String password = sc.nextLine();
		if(username.equals("user") && password.equals("Admin@123")) {
			System.out.println("Welcome to Home Page !!");
			
		}else {
			System.out.println("Invalid user credentials !!");
		}

	}

}
