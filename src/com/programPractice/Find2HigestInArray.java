package com.programPractice;

public class Find2HigestInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[]= {14,46,47,27,11,98,2};
		int largest=arr[0];
		int secondLargest=arr[0];
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]>largest) {
				secondLargest=largest;
				largest=arr[i];	
			}
			else if(arr[i]>secondLargest) {
				secondLargest=arr[i];	
			}
		}
		System.out.println("Largest: "+largest+" SecondLargest: "+secondLargest);

	}

}
