package com.interview;

public class CountVowelConstantInAString {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a = "Apple";
		a = a.toLowerCase();
		System.out.println("CharAt : "+a.charAt(1));
		int vowelCount = 0;
		int constantCount = 0;
		// char aArray[]=a.toCharArray();
		for (int i = 0; i < a.length(); i++) {
			if (a.charAt(i) == 'a' || a.charAt(i) == 'e' || a.charAt(i) == 'i' || a.charAt(i) == 'o'
					|| a.charAt(i) == 'u') {
				vowelCount++;
			} else if (a.charAt(i) > 'a' && a.charAt(i) < 'z') {
				constantCount++;
			}
		}
		System.out.println("Total Vowels count:" + vowelCount + " ,Total Constant Count: " + constantCount);
	}
}
