package com.interview;

public class FindFirstContineousUniqueSubstring16052025 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Find first continuous unique substring
		String str = "abcabcbb";	
		int n = str.length();
		int maxLength = 0;
		int start = 0;
		int end = 0;
		int[] lastIndex = new int[256]; // Assuming ASCII characters
		for (int i = 0; i < 256; i++) {
			lastIndex[i] = -1; // Initialize last index of all characters to -1
		}
		for (int i = 0; i < n; i++) {
			if (lastIndex[str.charAt(i)] >= start) {
				start = lastIndex[str.charAt(i)] + 1; // Update start index
			}
			lastIndex[str.charAt(i)] = i; // Update last index of the character
			if (i - start + 1 > maxLength) {
				maxLength = i - start + 1;
				end = i;
			}
		}
		System.out.println("First continuous unique substring: " + str.substring(end - maxLength + 1, end + 1));
		System.out.println("Length of the substring: " + maxLength);
		
		//Using java8 implement above logic
		
		String input = "abcabcbb";
		String result = input.chars()
				.mapToObj(c -> (char) c)
				.distinct()
				.collect(StringBuilder::new, StringBuilder::append, StringBuilder::append)
				.toString();
		System.out.println("First continuous unique substring using Java 8: " + result);
		
		
		

	}

}
