package com.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ArraysAsList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		List<Integer> lists=Arrays.asList(1,23,3,4,5);
		System.out.println(lists);
		List<Integer> square=lists.stream().map(x->x*x).collect(Collectors.toList());
		List<Integer> filterNumberWhichGreater20=square.stream().filter(x->x>20).collect(Collectors.toList());
		System.out.println(square);
		System.out.println("Number Which Greater than 20:  "+filterNumberWhichGreater20);
		
        // Stream String operations
		
		List<String> listString= Arrays.asList("Shamim","Ansari","Shams","Qamar");
		List<String> stringWhichIsStartFromSh=listString.stream().filter(str->str.startsWith("Sh")).collect(Collectors.toList());
		System.out.println("string Which Is Start From Sh :  "+stringWhichIsStartFromSh);
		List<String> stringWhichIsEndWithAr=listString.stream().filter(str->str.endsWith("ar")).collect(Collectors.toList());
		System.out.println("string Which Is End With Ar:  "+stringWhichIsEndWithAr);
		
		//3.	sorted: The sorted method is used to sort the stream.
		
		List listsToBeSorted=Arrays.asList(2,4,-1,0,3,123,4,5,6);
		//Number after sorting
		System.out.println(listsToBeSorted.stream().sorted().collect(Collectors.toList()));
		
		/*
		 Java stream provides a method sorted() which can sort List in ascending and descending order without you
		  to write any complex logic. By default sorting() method sorts the list in ascending order. 
		  If we want to sort in descending order we need to pass Comparator.reverseOrder() in sorted() method as a
		   parameter.
		 * */
		
		List<Integer> listOfNumberToBeSortedInDescendingOrder=Arrays.asList(3,4,90,11,0,6,177,11,4,3);
		List<Integer> listOfNumberAfterSortedInDescendingOrder=listOfNumberToBeSortedInDescendingOrder.stream().sorted(Comparator.reverseOrder()).
				collect(Collectors.toList());
		System.out.println("list Of Number After Sorted In Descending Order:  "+listOfNumberAfterSortedInDescendingOrder);
		
		//Code to get distinct number from list by using stream
		List<Integer> listOfNumberToBeExtractUniqueNumbers=Arrays.asList(3,4,90,11,0,6,177,11,4,3);
		System.out.println("List of unique numbers: "+listOfNumberToBeExtractUniqueNumbers.stream().distinct().collect(Collectors.toList()));
		
		

	}

}
