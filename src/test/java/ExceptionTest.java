package test.java;

public class ExceptionTest {

	public static void main(String[] args){
		
		int a=10;
		int b=0;
		
		try {
			
			int c=a/b;
		 
			String s=null;
			s.length();

		}
		catch(Exception e) {
			System.out.println("Inside e");
			e.printStackTrace();
			
		}

	}

}
