package com.interview;

public class CountMaxVowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "hello world";
		int maxVowelCount = 0;
		String[] words = input.split(" ");
		String maxVowelWord = "";
			for (String word : words) {
			int vowelCount = countVowels(word);
			if (vowelCount > maxVowelCount) {
				maxVowelCount = vowelCount;
				maxVowelWord = word;
			} else if (vowelCount == maxVowelCount) {
				maxVowelWord += ", " + word; // Append if same count
			}
		}	

	}

	private static int countVowels(String word) {
		// TODO Auto-generated method stub
		int count = 0;
		for (char c : word.toLowerCase().toCharArray()) {
			if ("aeiou".indexOf(c) != -1) {
				count++;
			}
		}
		System.out.println("Max Vowel Count: " + count);
		System.out.println("Word with Max Vowels: " + word);
		return count;
		}
		
	}