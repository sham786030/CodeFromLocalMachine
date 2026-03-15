package com.java8;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountOfEachCharactorFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String input = "shamim";
		
		   Map<String,Long> countMap = Arrays.stream(input.split("")).collect( Collectors.groupingBy(Function.identity(), Collectors.counting()));
           
		   for (Map.Entry<String, Long> entry : countMap.entrySet()) {
			   System.out.println(entry.getKey() + ": " + entry.getValue());
		   }

	}		

}
