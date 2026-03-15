package com.collection;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

public class ReverseLinkedList {

	public static void main(String[] args) {
		// Java Code to Reverse LinkedList

		LinkedList<String> linkedList = new LinkedList<>();
		LinkedList<String> linkedList1 = new LinkedList<>();
		linkedList.add("Jharkhand");
		linkedList.add("Bihar");
		linkedList.add("Gujrat");
		linkedList.add("Sikkim");
		System.out.println("Before sorting " + linkedList);
		Iterator<String> iterator = linkedList.descendingIterator();
		while (iterator.hasNext()) {
			String value = iterator.next();
			System.out.println(value);
			linkedList1.add(value);

		}
		System.out.println("After sorting " + linkedList1);
		//Java code to merge two linked list then sort it
		LinkedList<String> linkedList2 = new LinkedList<>();
		linkedList2.add("Delhi");
		linkedList2.add("Mumbai");
		linkedList2.add("Kolkata");
		linkedList2.add("Chennai");
		
		LinkedList<String> linkedList3 = new LinkedList<>();
		linkedList3.add("Chennai");
		linkedList3.add("Mumbai");
		linkedList3.add("Kolkata");
		linkedList3.add("Delhi");
		linkedList3.add("Delhi");
		Object linkedList3Array[]= linkedList3.stream().distinct().toArray();
		for (Object object : linkedList3Array) {
			System.out.println("Distict linkedList3 : "+object);
		}
		int size=linkedList2.size();
		System.out.println("LinkedList2 size : " + size);
		
		linkedList1.addAll(linkedList2);
		System.out.println("Merged LinkedList: " + linkedList1);
		// Sorting the merged linked list
		linkedList1.sort(Comparator.naturalOrder());
	
		System.out.println("Sorted Merged LinkedList: " + linkedList1);
		System.out.println("checking both the linkedList are same or not : "+linkedList3.equals(linkedList2));
		
		

	}

}
