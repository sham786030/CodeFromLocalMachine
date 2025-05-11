package com.interview;

import java.util.HashSet;
import java.util.Set;

public class FindDupCharIArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {1,2,1,3,4,3,5,6,5};
		Boolean isExists=false;
		Set<Integer> uniqueRecord=new HashSet<>();
		for(int i=0;i<arr.length;i++) {
			if(uniqueRecord.contains(arr[i])) {
				isExists=true;
				System.out.println("Duplicate integer is :"+arr[i]);	
			}
			else
				uniqueRecord.add(arr[i]);
			
		}
		

	}

}
