package com.interview;

public class RemoveWhiteSpaceFromString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str=" sha m i m    Ansa ri ";
		String strAfterTrim=str.trim();
		String strFinal="";
		String strArr[]=strAfterTrim.split(" ");
		for(int i=0;i<9;i++) {
			strFinal=strFinal.trim()+strArr[i].trim();
				//System.out.println(strArr[i]);
		}
		System.out.println(strFinal);

	}

}
