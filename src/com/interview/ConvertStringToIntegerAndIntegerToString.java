package com.interview;

public class ConvertStringToIntegerAndIntegerToString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=20;
		String str="123";
		String convIntToStr="";
		int convStrToInt;
		//Convert Str to Integer
		convStrToInt=Integer.parseInt(str);
		System.out.println(convStrToInt+20);
		
		//Convert integer to string
		
		convIntToStr=String.valueOf(a);
		System.out.println("Integer to String: "+convIntToStr+"SHAMIM");

	}

}
