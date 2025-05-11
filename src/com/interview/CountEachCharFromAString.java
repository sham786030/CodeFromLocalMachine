package com.interview;

import java.util.HashMap;
import java.util.Map;

public class CountEachCharFromAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="shamimansariamit";
		char strArray[]=str.toCharArray();
		Map<String,Integer> hashMap= new HashMap<>();
		int count=0;
		for(int i=0;i<strArray.length;i++) {
			if(hashMap.containsKey(String.valueOf(strArray[i]))) {
				int value=hashMap.get(String.valueOf(strArray[i]));
				//System.out.println("Value: "+value);
				hashMap.put(String.valueOf(strArray[i]), value+1);	
			}
			else 
				hashMap.put(String.valueOf(strArray[i]), 1);
		}
		System.out.println(hashMap);

	}

}
