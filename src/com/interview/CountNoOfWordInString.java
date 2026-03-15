package com.interview;

public class CountNoOfWordInString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence="Ham aapke hai kaun";
		int count=0;
		String[] convToStrArray=sentence.split(" ");
		for(String str:convToStrArray){
			System.out.println(str);
			count++;
		}
		
		/*
		 * for(int i=0;i<convToStrArray.length;i++){ count++; }
		 */
		System.out.println("No of words in a Sentence: "+count);

	}

}
