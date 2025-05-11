
/**
 * @author SAMIM ANSARI
 *
 */
/**
 * @author SAMIM ANSARI
 *
 */
public class MergeTwoString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str1="Shamim";
		String str2="Shamim";
		String str4= new String("Shamim");
		String str3=str1+str2;
		System.out.println(str3);
		System.out.println(str3.hashCode());
		System.out.println(str2.hashCode());
		System.out.println(str1.hashCode());
		System.out.println(str4.hashCode());
		System.out.println(str1.equals(str2));
		System.out.println(str1.equals(str4));
		System.out.println(str1==str2);
		System.out.println(str1==str4);
		

	}

}
