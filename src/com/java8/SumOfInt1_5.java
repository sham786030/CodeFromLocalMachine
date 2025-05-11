package com.java8;

import java.util.stream.IntStream;

public class SumOfInt1_5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sum=IntStream.of(1,2,3,4,5).sum();
		System.out.println(sum);
		
		  //In Java 8 - Find all even numbers greater than 2
        //Use streams
		
		IntStream.of(1, 2, 3, 4, 5)  //Numbers between 1 to 5
        .filter(n -> n > 2) //Find all numbers greater than 2
        .filter(n -> n % 2 == 0) //Filter - all even numbers
        .forEach(System.out::println); //display)
		
		//Get max number from list of integer
		
		System.out.println(IntStream.of(1,2,3,4,5,6).max());

	}

}
