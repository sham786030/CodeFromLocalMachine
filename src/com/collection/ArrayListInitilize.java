package com.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ArrayListInitilize {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//first way
		List<String> arrayList=new ArrayList<String>(Arrays.asList("shamim","ansari","america"));
		arrayList.add("USA");
		arrayList.add(0, "amit");
		System.out.println(arrayList);
		for(String item: arrayList) {
			System.out.println(" Item "+item);
		}
		
		//2nd way
		List<String> list=Arrays.asList("Abc","cdf","ghi");
		//list.add("jkl");//Its giving error
		list.set(2, "jkl");
		
		for (Iterator iterator = list.iterator(); iterator.hasNext();) {
			String string = (String) iterator.next();
			System.out.println(": "+string);
			
		}
		
		//3rd way
		List<String> list1 = Stream.of(
                "Apple",
                "Mango",
                "Orange"
                ).collect(Collectors.toList());
        for (String item : list1) {
            System.out.println(item);
        }
        
        //4th way using factory method in java 9
        List<String> list2 = List.of(
                "Apple",
                "Mango",
                "Orange"
                );
        for (String item : list2) {
            System.out.println(item);
        }
		
        //5th way 
        List<String> list3 = new ArrayList() {{
            add("Apple");
            add("Mango");
            add("Orange");
        }};
        for (String item : list3) {
            System.out.println(":: "+item);
        }

	}

}
