import java.util.Arrays;

public class TestA {

	public static void main(String[] args) {
		
		String s1="SHAMIM";
		char[] char1=s1.toCharArray();
		for(int i=0;i<char1.length; i++)
		{
			System.out.println("Char array :  "+char1[i]);
		}
		//java program to sort string array string in sorting order
		 String[] strings = {"orange", "apple", "banana", "grape"};
		 Arrays.sort(strings);
		 for(String s: strings)
			 System.out.println("String s are "+s);
		 
		 System.out.println(strings);
		
		System.out.println("Char array :  "+char1);
		StringBuffer sbf=new StringBuffer(s1);
		System.out.println(sbf.reverse());
		String s2=sbf.toString();
		
		int j=0;
		char[] a1=s1.toCharArray();
		char[] a2[];
		for(int i=s1.length()-1;i>=0;i--) {
			System.out.println(a1[i]);
		}
		
		

	}

}
