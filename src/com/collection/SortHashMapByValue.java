package com.collection;

import java.util.Map;

public class SortHashMapByValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String, Integer> map = Map.of(
				"one", 5,
				"two", 4,
				"three", 3,
				"four", 2,
				"five", 1
		);
		// Sorting the map by value	
			map.entrySet().stream()
			.sorted(Map.Entry.comparingByValue())
			.forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
		
	}

}
