package test.java;

public class StaticClass {
	int a=10;
	static int b=20;
	
	public static class StaticInnerClass{
		
		private void displsy() {
			//b=90;
			// TODO Auto-generated method stub
			System.out.println("inside StaticInnerClass" + "b :"+b);

		}
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//b=30;
     StaticClass.StaticInnerClass st=new StaticInnerClass();
     st.displsy();
     
	}

}
