package com.collection;

import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;

public class ReverseLinkedList {

	public static void main(String[] args) {
		// Java Code to Reverse LinkedList
		
		LinkedList<String> linkedList=new LinkedList<>();
		linkedList.add("Jharkhand");
		linkedList.add("Bihar");
		linkedList.add("Gujrat");
		linkedList.add("Sikkim");
		System.out.println("Before sorting "+linkedList);
		Iterator<String> it= linkedList.descendingIterator();
		//Iterator<String> it= linkedList.sort(Comparator<String> comptr);
		while(it.hasNext())
		{
			String itrValue=it.next();
			System.out.println(itrValue);
		}
		

	}

}
