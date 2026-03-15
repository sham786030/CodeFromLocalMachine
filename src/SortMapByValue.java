import java.util.*;
import java.util.stream.Collectors;

public class SortMapByValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, Integer> hashMap=new HashMap<>();
		hashMap.put("A", 20);
		hashMap.put("B",1);
		hashMap.put("D", 3);
		hashMap.put("C", 4);	
		
		
		 // Sort by value in ascending order
        Map<String, Integer> sortedMap = hashMap.entrySet()
            .stream()
            .sorted(Map.Entry.comparingByValue())  // Ascending order
            .collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue,
                (e1, e2) -> e1, // merge function
                LinkedHashMap::new // preserve insertion order
            ));

        // Print the sorted map
        sortedMap.forEach((k, v) -> System.out.println(k + " => " + v));
        System.out.println(hashMap.entrySet().size());
        
        //code to interchange the key and value in a hashmap
        HashMap<Integer, String> swappedMap = new HashMap<>();
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
			swappedMap.put(entry.getValue(), entry.getKey());
		}
        System.out.println("Swapped Map: " + swappedMap);
        
    
        
        
		
		// Sort by value in descending order
		Map<String, Integer> sortedMapDesc = hashMap.entrySet()
			.stream()
			.sorted(Map.Entry.<String, Integer>comparingByValue().reversed())  // Descending order
			.collect(Collectors.toMap(
				Map.Entry::getKey,
				Map.Entry::getValue,
				(e1, e2) -> e1, // merge function
				LinkedHashMap::new // preserve insertion order
			));

		// Print the sorted map in descending order
		sortedMapDesc.forEach((k, v) -> System.out.println(k + " => " + v));
		
		//Code to sort arraylist of string in descending order
		List<Integer> list = new ArrayList<>();
		list.add(1);
		list.add(2);
		list.add(0);
		list.add(9);
		List<Integer> list1= list.stream().sorted(Collections.reverseOrder()).collect(Collectors.toList());
		list1.forEach(System.out::println);
		
		
		//Code to get min and max from a list
		List<Integer> list2 = new ArrayList<>();
		list2.add(1);
		list2.add(2);
		list2.add(0);
		list2.add(9);
		int min = list2.stream().min(Integer::compare).orElseThrow();
		int max = list2.stream().max(Integer::compare).orElseThrow();
		System.out.println("Min:   " + min);
		System.out.println("Max:   " + max);
		
		
	}

}
