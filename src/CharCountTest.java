import java.util.HashMap;
import java.util.Map;

public class CharCountTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int count=0;
		String str="shamim";
		char[] char1=str.toCharArray();
		Map hashMap=new HashMap<>();
		for(char c: char1) {
			if(hashMap.containsKey(c)) {
				count=(int) hashMap.get(c);
				hashMap.put(c, count+1);
			}
			else {
				hashMap.put(c, 1);
			}
			
		}
		System.out.println(hashMap);
		

	}

}
