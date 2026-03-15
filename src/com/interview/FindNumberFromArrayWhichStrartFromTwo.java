package com.interview;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindNumberFromArrayWhichStrartFromTwo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Java program to find the number from an array which starts with 2
		int[] arr = { 40,567,367,234,2,23,45,67,89,90,12,34,56,78,90 };
		//convert arr to List array
		for (int num : arr) {
			String strNum = String.valueOf(num);
			if (strNum.startsWith("2")) {
				System.out.println("Number starting with 2: " + num);
			}
		}
		//Convert arr to List array using Java 8 Stream API
		List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.toList());
		list.stream()
				.filter(num -> String.valueOf(num).startsWith("2"))
				.forEach(num -> System.out.println("starting with 2: " + num));
		

	}

}
