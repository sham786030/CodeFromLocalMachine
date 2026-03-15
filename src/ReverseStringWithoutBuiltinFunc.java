import java.util.Iterator;

public class ReverseStringWithoutBuiltinFunc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Hello World";
		char[] reversedStr = reverseString(str);
		System.out.println(reversedStr);
		

	}

	private static char[] reverseString(String str) {
		// TODO Auto-generated method stub
		char arr[]=str.toCharArray();
		int j=0;
		 // 1. Initialize the 'rev' array with the same length as the input
	    char[] rev = new char[arr.length]; 
		for (int i=arr.length-1;i>=0;i--) {
		
			rev[j]=arr[i];
			j++;
		}
		return rev;
	}

}
