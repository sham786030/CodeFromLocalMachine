package com.collection;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MergeTwoArrayThenSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 3, 4, 5, 6, 7 };
		int b[] = { 1, 10, 7, 7, 8, 9, 0, 6 };
		// Using Arrays.copyOf to merge two arrays
		int[] mergedArray = new int[a.length + b.length];
		System.arraycopy(a, 0, mergedArray, 0, a.length);
		System.arraycopy(b, 0, mergedArray, a.length, b.length);
		// Sorting the merged array
		Arrays.sort(mergedArray);
		// Printing the sorted merged array
		System.out.println("Sorted Merged Array: " + Arrays.toString(mergedArray));

		// above code using java 8 stream

		int[] mergedArray1 = IntStream.concat(Arrays.stream(a), Arrays.stream(b)).sorted().toArray();
		System.out.println("Sorted Merged Array using Stream: " + Arrays.toString(mergedArray1));
		// java code to remove duplicates from the merged array
		int[] uniqueMergedArray = Arrays.stream(mergedArray1).distinct().toArray();
		System.out.println("Unique Sorted Merged Array: " + Arrays.toString(uniqueMergedArray));
		// get the count of unique elements in the merged array
		System.out.println("count of unique elements: " + Arrays.stream(uniqueMergedArray).count());

		System.out.println("Average of number " + Arrays.stream(uniqueMergedArray).average());

	}

}
