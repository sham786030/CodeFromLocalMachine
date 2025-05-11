package com.java8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ForEachMethodUsingStreamApi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> listOfString=Arrays.asList("I","am","going","to","Ranchi");
		listOfString.stream().forEach(x->System.out.println(x));

	}

}
