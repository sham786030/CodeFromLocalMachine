package com.java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TestLamdaExp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> lists=Arrays.asList(1,23,3,4,5,5,5);
		List<String> listString=Arrays.asList("Shamim","Ansari","Shams","Qamar");
		lists.forEach(x->System.out.println(x));
		
		System.out.println("*********");
		lists.stream().filter(t ->t>2 ).distinct().forEach(x->System.out.println(x));
		lists.stream().findFirst().ifPresent(x->System.out.println("First Element: "+x));
		lists.stream().filter(t ->t>0 ).sorted().distinct().forEach(x->System.out.println(x));
		listString.stream().filter(t ->t.endsWith("s")).sorted().forEach(x->System.out.println(x));
		//Java program input: UUUXYZUHHH
		           //  output: U3X1Y1Z1H3
		
		String input = "UUUXYZUHHH";
        Map<Character, Integer> charCountMap = new LinkedHashMap<>();

        // Count the frequency of each character
        for (char c : input.toCharArray()) {
            charCountMap.put(c, charCountMap.getOrDefault(c, 0) + 1);
        }

        // Build the output string
        StringBuilder output = new StringBuilder();
        for (Map.Entry<Character, Integer> entry : charCountMap.entrySet()) {
            output.append(entry.getKey()).append(entry.getValue());
        }

        // Print the result
        System.out.println(output.toString());
		
		

	}

}
