package com.java8;

import static org.hamcrest.CoreMatchers.startsWith;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class ForEachMethodEx {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Integer> list=new ArrayList();
		list.add(2);
		list.add(3);
		list.add(1);
		list.add(0);
		list.add(7);
		ListIterator<Integer> lit=list.listIterator();
		while(lit.hasNext()) {
			System.out.println("Inside ListIterator: "+lit.next());
		}
		for(int i:list) {
			i=i+2;
			//it will give exception "Exception in thread "main" java.util.ConcurrentModificationException"
			//list.add(i);
			
			System.out.println(i);	
			
		}
		System.out.println("Using method reference");
		System.out.println("list.stream.count: "+list.stream().filter(i->i>2).collect(Collectors.toList()));
		System.out.println(list.stream().map(i->i+2).collect(Collectors.toList() ));
		//list.forEach(i->System.out.println(i));
		list.forEach(System.out::println);

	}

}
