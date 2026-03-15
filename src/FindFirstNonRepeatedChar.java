import java.util.HashMap;
import java.util.Map;

public class FindFirstNonRepeatedChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str= "swiss";
		char [] charArray= str.toCharArray();
		int count=0;
		Map<Character, Integer> hashMap= new HashMap<>();
		for(int i=0;i<charArray.length;i++) {
			
			if(hashMap.containsKey(charArray[i])) {
				
				hashMap.put(charArray[i], hashMap.get(charArray[i])+1);
			}
			else {
				hashMap.put(charArray[i], 1);
			}
			
			
		}
		
		for(int i=0;i<charArray.length;i++) {
			
			if(hashMap.containsKey(charArray[i])) {
				int k=hashMap.get(charArray[i]);
				System.out.println("k  "+k);
				if(k==1) {
					System.out.println("first non repeated char "+charArray[i]);
				}
				else{}
				break;
			}
				
		}
		System.out.println(hashMap);
		for(Map.Entry<Character, Integer> entry: hashMap.entrySet() ) {
			
			
			System.out.println(entry.getKey());
			System.out.println(entry.getValue());
		}

	}

}
