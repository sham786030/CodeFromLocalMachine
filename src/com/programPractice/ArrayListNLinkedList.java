package com.programPractice;

import java.util.ArrayList;
import java.util.LinkedList;

import javax.sound.sampled.Line;

public class ArrayListNLinkedList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> arrayList=new ArrayList<>();
		LinkedList<String> linkedList=new LinkedList<>();
		arrayList.add("Shams");
		arrayList.add(new String("Shams"));
		arrayList.add(2, "SHAMIm");
		arrayList.add(3, "Pratik");
		arrayList.add(4, "Pratik");
		arrayList.add(4, null);
		System.out.println("=============== "+arrayList.get(4));
		//arrayList.add(6, "Pratik");//java.lang.IndexOutOfBoundsException: Index: 6, Size: 5
		linkedList.add("Shams Qamar");
		linkedList.add("Pratap");
		linkedList.add(1, "Q");
		linkedList.add("Q");
		linkedList.addAll(1,arrayList);
		//linkedList.clear();
		System.out.println("getFirst: "+linkedList.getFirst());
		System.out.println("getLast: "+linkedList.getLast());
		System.out.println("indexOf: "+linkedList.indexOf("Q"));
		System.out.println("lastIndexOf: "+linkedList.lastIndexOf("Q"));
		System.out.println("peek: "+linkedList.peek());
		System.out.println("peekFirst: "+linkedList.peekFirst());
		System.out.println("peekLast: "+linkedList.peekLast());
		System.out.println("poll: "+linkedList.poll());
		System.out.println("pollFirst: "+linkedList.pollFirst());
		System.out.println("Offer: "+linkedList.offer("Offer"));
		System.out.println("OfferFirst: "+linkedList.offerFirst("OfferFirst"));
		System.out.println("OfferLast: "+linkedList.offerLast("OfferLast"));
		//System.out.println("pop: "+linkedList.pop());
		
		
		//linkedList.add(null,8101);
		//arrayList.addAll(linkedList);
		//linkedList.addAll(arrayList);
		System.out.println("arraylist: "+arrayList);
		System.out.println("likedList: "+linkedList);
		System.out.println(linkedList.size());

	}

}
