
public class MultiTryCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stuba
		int a=20;
		try {
			a=a/0;
		}
		
		catch(ArithmeticException e)
		{
			e.printStackTrace();
			try {
				
			}
			catch(Exception e1) {
				e1.printStackTrace();
				
			}
		}
		catch(Exception e) {
			System.out.println("Inside Exception");
			e.printStackTrace();
			
		}

	}

}
