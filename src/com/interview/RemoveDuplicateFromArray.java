package com.interview;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {4,5,6,7,8,9,4,6};
		Set<Integer> uniqueNumbers=new HashSet<>();
		//uniqueNumbers.add(arr);
		for(int i=0;i<arr.length;i++) {
			uniqueNumbers.add(arr[i]);
		}
		System.out.println("After Removing duplicates from an array: "+uniqueNumbers);

	}

}
