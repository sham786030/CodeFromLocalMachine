package com.interview;

public class PrintFirstNonRepeatedCharFromAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Incomplete
		String str="shamims";
		char charArr[]=str.toCharArray();
		for(int i=0;i<str.length();i++) {
		  for(int j=i+1;j<str.length();j++) {
			  if(charArr[i]!=charArr[j]) {
				  System.out.println(charArr[i]+" "+charArr[j]);
				  
			  }  
		  }
			
		}

	}

}
