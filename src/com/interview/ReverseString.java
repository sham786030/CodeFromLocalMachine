package com.interview;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String strToBeRevesre="shams";
		String reversedStr = "";
		char arrChar[]=strToBeRevesre.toCharArray();
		for(int i=arrChar.length-1;i>=0;i--) {
			//String str=arrChar[i];
			reversedStr=reversedStr+arrChar[i];
			
			
		}
		System.out.println(reversedStr);

	}

}
