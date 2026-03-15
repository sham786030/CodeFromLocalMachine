import java.util.HashSet;
import java.util.Set;

public class FindMissingNumberMethod2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int array[]= {1,2,3,4,5,7,8,10,12};
		findMissingValues(array);
		
	}
		
		public static void findMissingValues(int[] array) {
	        Set<Integer> set = new HashSet<>();
	        for (int num : array) {
	            set.add(num);
	        }

	        System.out.print("Missing numbers: ");
	        for (int i = 1; i <= 12; i++) {
	            if (!set.contains(i)) {
	                System.out.print(i + " ");
	            }
	        }

	}

}
//op: Missing numbers: 6 9 