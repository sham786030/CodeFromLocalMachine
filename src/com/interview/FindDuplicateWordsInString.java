package com.interview;

import java.util.HashMap;
import java.util.Map;

public class FindDuplicateWordsInString {
	public static void main(String[] args) {
        String input = "This is a test. This test is only a test.";

        // Call the method to find duplicate words
        findDuplicateWords(input);
    }

    public static void findDuplicateWords(String input) {
        // Convert the string to lowercase and split it into words
        String[] words = input.toLowerCase().split("\\W+");

        // Use a HashMap to count occurrences of each word
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // Print words that appear more than once
        System.out.println("Duplicate words:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + ": " + entry.getValue());
            }
        }
    }

}
