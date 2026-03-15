package com.interview;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class EY_Interview06052025 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
	//Input provided by Interviewer
		
		List<String> input = Arrays.asList("one", "two", "three", "four", "five");
		
	/*
	 * Output:
			3, [one, two]
			4, [five, four]
			5, [three]
					
	*/
		
		// Grouping by string length
		
        Map<Integer, List<String>> grouped = input.stream()
                .collect(Collectors.groupingBy(String::length));
        System.out.println("grouped   :  "+grouped);

        // Sorting and printing by key
        grouped.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.println(entry.getKey() + ", " + entry.getValue()));
	}

}
