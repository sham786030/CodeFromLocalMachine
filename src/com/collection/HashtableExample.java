package com.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Hashtable;
import java.util.List;
import java.util.Map.Entry;
import java.util.Set;

public class HashtableExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hashtable<String, String> hashtable=new Hashtable<>();
		hashtable.put("Z", "Z");
		hashtable.put("ClassA", "A");
		hashtable.put("ClassB", "B");
		//System.out.println(hashtable);
		Enumeration<String> hashTableEnum= hashtable.keys();
		while(hashTableEnum.hasMoreElements()) {
			String hashTableKey=hashTableEnum.nextElement();
			System.out.println("Keys : "+hashTableKey);
			System.out.println(hashtable.get(hashTableKey));
			//System.out.println(hashtable.get);
		}
		/*Method 2: Using keySet() method of Map and Enhance for loop*/
		Set<String> setOfKeys = hashtable.keySet();
		 // convert to ArrayList of key set 
        List<String> alKeys 
            = new ArrayList<String>(hashtable.keySet()); 
        System.out.println("alKeys "+alKeys);
        Collections.reverse(alKeys);
        
     // iterate LHM using reverse order of keys 
        for (String strKey : alKeys) { 
            System.out.println("Key : " + strKey + "\t\t"
                               + "Value : "
                               + hashtable.get(strKey)); 
        } 
		//Set<String> keys=hashtable.entrySet();
		for(String key: setOfKeys) {
			
			System.out.println(" Values: "+hashtable.get(key));
			
		}

	}

}
