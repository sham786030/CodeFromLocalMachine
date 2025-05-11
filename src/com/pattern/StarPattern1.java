package com.pattern;

public class StarPattern1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		for(int i=9;i>=0;i--)
		{
			//System.out.println("*");
			for(int j=i;j>0;j--)
			{
				System.out.print("*");
			}
			System.out.println();
			
		   for(int j=i;j<10;j++)
			   
			{
			   
				System.out.print(" ");
			   
			}
		}

		}

}
