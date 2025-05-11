import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class HashMapKeyValueInterChange {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,String> hashMap=new HashMap<String,String>();
		Map<String,String> hashCopy=new HashMap<String,String>();
		hashMap.put("1", "A");
		hashMap.put("2", "B");
		hashMap.put("3", "C");
		hashMap.put("4", "D");
		hashMap.put("5", "D");
		
		Iterator it=hashMap.entrySet().iterator();
		while(it.hasNext()) {
			Map.Entry<String, String> entry=(Entry<String, String>) it.next();
			String key=entry.getKey();
			String value=entry.getValue();
			hashCopy.put(value, key);
			
		}
		System.out.println(hashCopy);

	}

}
//{A=1, B=2, C=3, D=5}
