package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindDuplicateCharFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Define a string to find duplicate characters using Java 8
		String input = "vivek kadiyan";
		List<String> duplicateCharacter = Arrays.stream(input.split(""))
				.collect(Collectors.groupingBy(ch -> ch, Collectors.counting())).entrySet().stream()
				.filter(cha -> cha.getValue() > 1).map(in -> in.getKey()).collect(Collectors.toList());
		System.out.println("Duplicate character::::" + duplicateCharacter);
		
		
	}
	
}
