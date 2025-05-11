package com.collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapValPutIntoArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<String> arrayList=new ArrayList<String>();
		HashMap<String, String> hashMap=new HashMap<String,String>();
		hashMap.put("1", "A");
		hashMap.put("2", "B");
		hashMap.put("3", "C");
		hashMap.put("4", "D");
		hashMap.put("5", "E");
		  
		for(Entry<String, String> entry: hashMap.entrySet()) {
			arrayList.add(entry.getKey());
			System.out.println(entry.getValue());	
		}
		
		System.out.println(hashMap.entrySet());
		System.out.println(arrayList);
	}

}
