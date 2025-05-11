package test.java;

public class FunctionalInterfDefaultMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		FuncTest funcTest=new FuncTest();
		//funcTest.m1();
		funcTest.m5();

	}

}
class FuncTest implements FunctionalIntf,FunctionalIntf2{

	@Override
	public void m3() {
		// TODO Auto-generated method stub
		FunctionalIntf.super.m3();
	}

	@Override
	public void m5() {
		// TODO Auto-generated method stub
		FunctionalIntf2.super.m5();
	}

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println("Overridded m1 abstract method in FunctTest");
		
	}
	
	
	
}

@FunctionalInterface
interface FunctionalIntf{
	
public void m1();
//public void m2();
default void m3() {
	System.out.println("m3 default method from FunctionalIntf");
}
default void m5() {
	System.out.println("m5 default method from FunctionalIntf");
}
public static void m4() {
	System.out.println("m4 static method from FunctionalIntf");
}

}

@FunctionalInterface
interface FunctionalIntf2{
	
public void m1();
//public void m2();
default void m3() {
	System.out.println("m3 default method from FunctionalIntf2");
}
default void m5() {
	System.out.println("m5 default method from FunctionalIntf2");
}
public static void m4() {
	System.out.println("m4 static method from FunctionalIntf2");
}

}

