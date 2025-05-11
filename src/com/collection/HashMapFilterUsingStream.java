package com.collection;

import java.util.HashMap;
import java.util.HashSet;

public class HashMapFilterUsingStream {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  HashMap<Integer, String> hashMap=new HashMap();
		hashMap.put(1, "A");
		hashMap.put(2, "B");
		hashMap.put(3, "A");
		HashSet hashSet=new HashSet<String>();
		hashSet.add("Shamim");
		hashSet.add("Ansari");
		hashSet.add("Shamim");
		System.out.println(hashSet);
		//HashMap<Integer, String> filterMap=new HashMap<Integer, String>;
		//filterMap=filterMap.entrySet().stream().filter(p);
		for(Integer str:hashMap.keySet()) {
			System.out.println("================="+hashMap.get(str));
		}
		System.out.println("================ : "+hashMap.keySet());

	}

}
