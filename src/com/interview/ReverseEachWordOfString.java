package com.interview;

public class ReverseEachWordOfString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello World";
		String strArr[]=str.split(" ");
		 String reverseWord="";  
		    for(String w:strArr){  
		        StringBuilder sb=new StringBuilder(w);  
		        sb.reverse();  
		        reverseWord+=sb.toString()+" ";  
		    }  
		 System.out.println("Reversed String of string: "+reverseWord);
	}

}
