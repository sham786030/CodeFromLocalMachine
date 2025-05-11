package com.interview;

public class PrintDuplicateCharFromStr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "shamims";
		// int j=0;
		char charArr[] = str.toCharArray();
		for (int i = 0; i < charArr.length; i++) {
			for (int j = i + 1; j < charArr.length; j++) {
				if (charArr[i] == charArr[j]) {
					System.out.println("Duplicates charactors is: " + charArr[j]);
				}
			}
		}	
	}
}
