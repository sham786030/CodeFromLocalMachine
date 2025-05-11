import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamApiTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n=10;
		ArrayList<Integer> arrayList=new ArrayList<>();
		arrayList.add(10);
		arrayList.add(11);
		arrayList.add(12);
		arrayList .add(13);
		arrayList.add(13);
		arrayList.add(14);
	List list=	arrayList.stream().filter(i->i>10).collect(Collectors.toList());
	Set<Integer> set=arrayList.stream().filter(i->i>10).collect(Collectors.toSet());
	List listUpdate=arrayList.stream().map(i->i+9).collect(Collectors.toList());
	System.out.println(list);
	System.out.println(listUpdate);
	Iterator itr=set.iterator();
	ListIterator it=list.listIterator();
	while(it.hasNext()) {
		System.out.println(it.next());
		
	}
	while(itr.hasNext()) {
		System.out.println("Set: "+itr.next());
		
	}

		
		
	}

}
