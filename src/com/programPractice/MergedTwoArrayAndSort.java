package com.programPractice;

import java.util.Arrays;

public class MergedTwoArrayAndSort {
	
	private static int[] mergeArray(int a[],int b[])
	{
		int mergeArray[]=new int[a.length+b.length];
		System.out.println("mergeArray lengh: "+mergeArray.length);
		int i=0,j=0,k=0;
		while(i<a.length)
		{
			//System.out.println(a.length);
			mergeArray[k]=a[i];
			i++;
			k++;
		}
		k=0;
		System.out.println(a.length);
		while(j<b.length)
		{
			System.out.println(b.length);
			mergeArray[k]=b[j];
			j++;
			k++;
		}
		
		//Arrays.sort(mergeArray);
		//Arrays.sort(mergeArray);
		  //Sort the array in ascending order using two for loops    
        for (int ii = 0; ii <mergeArray.length; ii++) {     
          for (int jj = ii+1; jj <mergeArray.length; jj++) {     
              if(mergeArray[ii] >mergeArray[jj]) {      //swap elements if not in order
                int temp = mergeArray[ii];    
                mergeArray[ii] = mergeArray[jj];    
                 mergeArray[jj] = temp;    
               }     
            }     
        } 
		System.out.println(Arrays.toString(mergeArray));
		//System.out.println(mergeArray);
		return mergeArray;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {2,5,6,7,9,10};
		int b[]= {-10,3,10,8,11};
		int mergeArray1[]=mergeArray(a, b);
		System.out.println(Arrays.toString(a));
		System.out.println(Arrays.toString(b));
		System.out.println(Arrays.toString(mergeArray1));

	}

}
