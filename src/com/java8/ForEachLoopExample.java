package com.java8;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;

public class ForEachLoopExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List list=new ArrayList<Integer>();
		list.add(10);
		list.add(2);
		list.add(30);
		/*Comparator<Integer> cr=new Comparator<Integer>() {
			
			@Override
			public int compare(Integer o1, Integer o2) {
				// TODO Auto-generated method stub
				if(o1.equals(list))
				return 0;
			}
		};*/
		
		//list.sort(null);
		Collections.sort(list);
		
		list.forEach(i->System.out.println(i));
		//System.out.println(list);

	}

}
