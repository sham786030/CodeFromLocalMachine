package com.collection;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;

public class CovertArrayToVector {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String arra[]= {"Shamim","Ansari","Kishan","Zebra","Apple","Tray"};
		Vector<String> vector=new Vector<>();
		Collections.addAll(vector, arra);
		//Collections.addAll(arra, vector);
		ArrayList<String> al=new ArrayList<>();
		al.addAll(vector);
		System.out.println(vector);
		System.out.println(al);

	}

}
