package com.interview;

public class FindLongestStringFromStringArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Find the longest string from a string array
		String[] strArray = { "apple", "banana", "cherry", "date", "elderberry" };
		String longestString = "";
		for (String str : strArray) {
			if (str.length() > longestString.length()) {
				longestString = str;
			}
		}
		System.out.println("Longest string in the array: " + longestString);
		//Find second longest string from a string array
		String secondLongestString = "";
		for (String str : strArray) {
			if (str.length() > secondLongestString.length() && !str.equals(longestString)) {
				secondLongestString = str;
			}
		}
		System.out.println("Second longest string in the array: " + secondLongestString);

	}

}
