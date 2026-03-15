package com.collection;

import java.util.Arrays;

public class FindSecondLargestnumberFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr = { 1, 2, 3, 4, 5, 6, 7, 8, 9,0,20,21,-1, -2, -3, -4, -5, -6, -7, -8, -9 };
		//Java code to find second largest number from an array
		Arrays.sort(arr);
		System.out.println("Sorted Array: " + Arrays.toString(arr));
		int secondLargest = arr[arr.length - 2];
		System.out.println("Second Largest Number: " + secondLargest);
		

	}

}
