package com.interview;

import java.util.HashSet;
import java.util.Set;

public class IntersectionOfTwoArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 3, 4, 5, 6, 7 };
		int b[] = { 1, 10, 7, 7,8,9,0,6 };
		Set<Integer> hashSet = new HashSet<Integer>();
		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < b.length; j++)
				if (a[i] == b[j]) {
					// System.out.println(b[j]);
					hashSet.add(b[j]);
					System.out.println("Intersection: " + b[j]);
				}
		}
		System.out.println(hashSet);
		
	}

}
