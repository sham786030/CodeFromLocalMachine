package com.interview;

import java.util.Arrays;

public class CheckTwoStrAreAnagram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String fstring="apple";
		//fstring.
		int cnt=0;
		String sString="eppla";
		char fStringArr[]=fstring.toCharArray();
		char sStringArr[]=sString.toCharArray();
		
	    System.out.println("Test:"+Arrays.equals(fStringArr, sStringArr));
		if(fStringArr.length==sStringArr.length) {
		for(int i=0;i<fStringArr.length;i++) {
			for(int j=0;j<sStringArr.length;j++) {
				if(fStringArr[i]==sStringArr[j]) {
					cnt++;
					System.out.println(fStringArr[i]);
					break;
				}
			}
		}
		if(cnt==fStringArr.length) {
			System.out.println("Both Strings are Anagram");
		}
		else {
			System.out.println("Its not Anagram!!!");

		}
		}
		else
			System.out.println("Its not Anagram");

	}

	private static Object[] Object(char[] fStringArr) {
		// TODO Auto-generated method stub
		return null;
	}

}
