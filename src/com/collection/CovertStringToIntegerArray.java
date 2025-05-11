package com.collection;

public class CovertStringToIntegerArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str= "12 34 45 65 76 31";
		String splittedArray[]= str.split(" ");
		int intArray[] = new int[splittedArray.length];
		for(int i=0;i<splittedArray.length;i++) {
			intArray[i]=Integer.parseInt(splittedArray[i]);
			System.out.println(intArray[i]);
		}
	}
}
