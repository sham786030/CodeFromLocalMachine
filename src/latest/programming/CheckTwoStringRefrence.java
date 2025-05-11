package latest.programming;

public class CheckTwoStringRefrence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Check two string reference
		
				String s1 = "abc";
				String s2 = "abc";
				String s3= new String("abc");
				String s4= new String("abc");

				System.out.println("s3 == s4 is:" + (s1 == s2));

	}

}
