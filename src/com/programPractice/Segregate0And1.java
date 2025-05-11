package com.programPractice;

public class Segregate0And1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {0,1,1,0,0,0,1,1};
		//op: 1,1,1,1,0,0,0,0
		int count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==1)
			{
				count++;
			}
		}
		for(int i=0;i<count;i++)
		{
			a[i]=1;
		}
		for(int i=count;i<a.length;i++)
		{
			a[i]=0;
		}
		for(int i=0;i<a.length;i++)
		{
			System.out.print(a[i]+",");
		}

	}

}
