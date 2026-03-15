package com.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class FindSecondHighestNumberFrmArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> list= Arrays.asList(4,5,6,32,9,10);
		Integer integ=list.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(-1);
        System.out.println("2nd Highest Number from array "+integ);
	}

}
