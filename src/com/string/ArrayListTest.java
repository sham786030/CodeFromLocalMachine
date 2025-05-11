package com.string;

import java.util.ArrayList;

public class ArrayListTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList s=new ArrayList();
		//ArrayList s1=null;
		ArrayList s1=new ArrayList();
	    s1=s;
		s.add("abc");
		s.add("Shamim");
		s1.add("def");
		s1.add("def");
		s.add("ghi");
		addMoreToList(s1);
		System.out.println("s1 : "+s1.size());//7
		System.out.println("s : "+s.size());//7
		System.out.println(s1);
		System.out.println(s);

	}

	private static void addMoreToList(ArrayList s1) {
		// TODO Auto-generated method stub
		s1.add("shami");
		s1.add("Shimu");
		ArrayList s2=new ArrayList();
		s2.add("Nan");
		s1.add(s2);
		System.out.println(s2);
		
	}

}
