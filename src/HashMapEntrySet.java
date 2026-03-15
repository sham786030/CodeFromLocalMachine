import java.util.*;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;

public class HashMapEntrySet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<String, String> hashMap=new HashMap<>();
		ConcurrentHashMap<String, String> cs=new ConcurrentHashMap();
		hashMap.put("A","12");
		hashMap.put("B","11");
		hashMap.put("C","1");
		hashMap.put("D","2");
		System.out.println("Size: "+hashMap.size());
		
		
		//Sort map by value
		 Set<Entry<String, String>> set1 = hashMap.entrySet();
	        List<Entry<String, String>> list = new ArrayList<Entry<String, String>>(set1);
		
		Collections.sort(list, new Comparator<Map.Entry<String, String>>() {

			@Override
			public int compare(Entry<String, String> o1, Entry<String, String> o2) {
				// TODO Auto-generated method stub
				return (o2.getValue()).compareTo(o1.getValue())	;		}
		});
		for(Entry<String, String> entry:list){
           System.out.println(entry.getKey()+" ==== "+entry.getValue());
       }
		
		//get All keys
		Set set=hashMap.keySet();
		
		Iterator itr=set.iterator();
		while(itr.hasNext())
		{		
			System.out.println("Inside key iterator: "+itr.next());
		}
		//print all values
		System.out.println(hashMap.values()); 
		System.out.println(set);
		for(Entry<String, String> entry:hashMap.entrySet()) {
			
			String key=entry.getKey();
			String value=entry.getValue();
			System.out.println(key+"->"+value);
			//CouncurrentModificationException will throw
			//hashMap.put(value, key);
			cs.put(value, key);
			
		}
		System.out.println(cs);
		
		//Java code sort hashMap by key
		Map<String, String> sortedMap = new HashMap<>();
		hashMap.entrySet()
			.stream()
			.sorted(Map.Entry.comparingByKey())
			.forEachOrdered(x -> sortedMap.put(x.getKey(), x.getValue()));
		System.out.println("Sorted Map by key: " + sortedMap);
		//Java code sort hashMap by value
		Map<String, String> sortedMapByValue = new HashMap<>();
		hashMap.entrySet()
			.stream()
			.sorted(Map.Entry.comparingByValue())
			.forEachOrdered(x -> sortedMapByValue.put(x.getKey(), x.getValue()));
		System.out.println("Sorted Map by value: " + sortedMapByValue);
	

	}

}

