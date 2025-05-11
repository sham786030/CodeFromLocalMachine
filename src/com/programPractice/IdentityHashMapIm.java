package com.programPractice;

import java.io.StreamCorruptedException;
import java.util.HashMap;
import java.util.IdentityHashMap;

public class IdentityHashMapIm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		IdentityHashMap identityHashMap=new IdentityHashMap();
		HashMap hashMap=new HashMap<>();
		hashMap.put("Shamim", 10);
		hashMap.put("shamim",30);
		hashMap.put("fgg",30);
		hashMap.put(null,30);
		hashMap.put(null,60);
		hashMap.put(new String("Shamim1"),10);
		identityHashMap.put("ABC", 10);
		//identityHashMap.put(null, 10);
		identityHashMap.put(null, 10);
		identityHashMap.put("ABC",20);
		identityHashMap.put("CDF",20);
		identityHashMap.put(new String("ABC"), 10);
		identityHashMap.put(new String("shamim"), 100);
		identityHashMap.putAll(hashMap);
		//System.out.println(hashMap.remove("shamim"));
		//System.out.println(hashMap.containsValue(10));
		System.out.println(hashMap.hashCode());
		System.out.println(identityHashMap.hashCode());
		//995451664
		//1278053012
		//hashMap.hashCode();
		System.out.println(hashMap.isEmpty());
		System.out.println("identityHashMap: "+identityHashMap+" Size :"+identityHashMap.size());
		System.out.println("hashMap: "+hashMap+" hashMap Size :"+hashMap.size());
		System.out.println(identityHashMap.containsKey("shamim"));
		System.out.println(identityHashMap.get("shamim"));
		
		
		

	}

}
