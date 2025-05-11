package com.collection;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.stream.Collectors;

public class ArrayListReoveDuplicates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList arrayList=new ArrayList();
		arrayList.add(1);
		arrayList.add(2);
		arrayList.add(3);
		arrayList.add(14);
		arrayList.add(5);
		arrayList.add(1);
		LinkedList llist=new LinkedList<>(arrayList);
		//Remove duplicates using linkedHashSet
		LinkedHashSet linkedHashSet= new LinkedHashSet<>(arrayList);
		System.out.println("LinkedHash Set "+linkedHashSet);
		//Remove duplicate using stream api java8
		
		List<Integer> afterremoduplicates=(List<Integer>) arrayList.stream().distinct().collect(Collectors.toList());
		System.out.println("Using stream after remov duplicate :"+afterremoduplicates);
		
		
		ListIterator li=arrayList.listIterator();
		while(li.hasNext()) {
			System.out.println(""+li.next());
			
			
		}
		   // Remove duplicates
        ArrayList<Integer>
            newList = removeDuplicates(arrayList);
  
        // Print the ArrayList with duplicates removed
        System.out.println("ArrayList with duplicates removed: "
                           + newList);
	}
	
	
	 // Function to remove duplicates from an ArrayList
    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list)
    {
  
        // Create a new ArrayList
        ArrayList<T> newList = new ArrayList<T>();
  
        // Traverse through the first list
        for (T element : list) {
  
            // If this element is not present in newList
            // then add it
            if (!newList.contains(element)) {
  
                newList.add(element);
            }
        }
  
        // return the new list
        return newList;
    }

}
