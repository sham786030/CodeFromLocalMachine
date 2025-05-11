package com.collection;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapGetKeysHasSameValues {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       HashMap<Integer, String> hashMap=new HashMap<Integer,String>();
       ArrayList<String> arrayList = null;
       hashMap.put(101, "A");
       hashMap.put(102, "A");
       hashMap.put(103, "A");
       hashMap.put(104, "B");
       hashMap.put(105, "B");
       hashMap.put(106, "B");
       hashMap.put(107, "C");
       //hashMap.entrySet().stream().filter(map->)
       System.out.println(hashMap);
       Iterator it=hashMap.entrySet().iterator();
       System.out.println("EntrySet"+hashMap.entrySet());
       for (String string : hashMap.values()) {
    	   System.out.println("values : "+string);
    	    arrayList=new ArrayList<>();
    	   arrayList.addAll(hashMap.values());
		
	}
       for (Integer integer : hashMap.keySet()) {
    	   System.out.println("keys : "+integer);
    	    arrayList=new ArrayList<>();
    	   //arrayList.addAll(hashMap.set());
		
	}
       
	System.out.println("arrayList"+arrayList);
       
       System.out.println("EntryKey"+it);
       while(it.hasNext())
       {
    	   Map.Entry<Integer, String> entry = (Entry<Integer, String>) it.next(); 
           System.out.println("Key = " + entry.getKey() +  
                               ", Value = " + entry.getValue()); 
       }
       
	}

}
