import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class RemoveDupFrmArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,3,3,4,5,5,6,6,66,7,7};
		
		List<int[]> list= Arrays.asList(arr);
		Set<Integer> hashSet= new LinkedHashSet<>(Arrays.asList(1,2,3,2,4,1));
        System.out.println(hashSet);
	}

}
