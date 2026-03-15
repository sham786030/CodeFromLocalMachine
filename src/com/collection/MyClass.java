package com.collection;

import java.util.HashMap;
import java.util.Map;

public class MyClass {
	   public static void main(String args[]) {
	          Map<String, String> hashMap = new HashMap<String, String>();
	          String str = new String("a");
	          String str1 = new String("a");
	          System.out.println(str == str1); // false
	          System.out.println("str1 : "+str1); // true
	          //hashMap.put(new String("a"), "audi");
	          //hashMap.put(new String("a"), "ferrari");
	          hashMap.put(str, "audi");
	          hashMap.put(str1, "ferrari");
	          System.out.println(hashMap);
	          //Find duplicate words in a string
	          
	   }
	}

