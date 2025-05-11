
public class PrivateVariableTest extends A
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PrivateVariableTest privateVariableTest=new PrivateVariableTest();
		int a=40;
		A a1=new A();
		a1.a=a1.a+a;
		System.out.println("Value of a: "+a1.a);
		//System.out.println(b);
		

	}
	
	public PrivateVariableTest() {
		// TODO Auto-generated constructor stub
		System.out.println("class PrivateVariableTest constructor");
	}

}

class A{
	 int a=30;
	 private int c=49;
	
	A()
	{
		a=20;
		
		System.out.println("Class A constructor");
	}
	static {
		int b=10;
		System.out.println("Static block b: "+b);
	}
}

