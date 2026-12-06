package com.stringhandling;

public class TestStrDemo14 {

	public static void main(String[] args) {

		String phone = "938101277";

		boolean isValid = phone.matches("[6-9] {1}[0-9] {9}");
		System.out.println(isValid);
		String aadhar = "363748479473";
		boolean isValidAadhar = aadhar.matches("[2-9][0-9]{11}");
		System.out.println(isValidAadhar);
		
		String pan ="abCDE1234G";
		boolean isPanValid=pan.matches("[a-z/A-Z]{5}[0-9]{4}[a-z/A-Z]");
		System.out.println(isPanValid);
	}

}
