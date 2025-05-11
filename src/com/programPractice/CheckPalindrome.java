package com.programPractice;

public class CheckPalindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int n=555;
		int remaider,sum=0,temp;
		temp=n;
		int dev;
		
		//System.out.println("Dev :"+dev+" remainder: "+remaider);
		while(n>0){
			remaider=n%10;
			sum=(sum*10)+remaider;
			n=n/10;
				
		}
		if(temp==sum) {
			System.out.println("Palindrome");
			
		}
		else {
			System.out.println("Not Palindrome");
		}
		

	}

}
