package com.interview;

public class FindFirstNonRepeatedCharFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Find first non-repeated character from a string using stream API
		String input = "ranchiran";
		//op: w
		char[] chars = input.toCharArray();
		for(int i=0; i <chars.length; i++) {
			for(int j=0; j <chars.length; j++) {
				if(chars[i] == chars[j] && i != j) {
					
					break; // If a match is found, break the inner loop
				}
				if(j == chars.length - 1) { // If we reach the end of the inner loop without finding a match
					System.out.println("First non-repeated character: " + chars[i]);
					return; // Exit the method after finding the first non-repeated character
				}
			}
		}
		
		
		

	}

}
