package com.interview;

public class CheckStringContainsOnlyDigit {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str="123398";
		if(str.matches("\\d+") && str.length()>2) {
			System.out.println("String contains only digit");
		}
		//To check string contain alphanumeric
		if(str.matches("^[a-zA-Z0-9]*$")) { //[a-zA-Z0-9]+
			System.out.println("String contains alphanumeric");
		}
		

	}

}
