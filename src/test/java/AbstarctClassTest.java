package test.java;

public class AbstarctClassTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbsExtend absExtend=new AbsExtend(1);
		absExtend.m1();
		absExtend.abc();
		Intf1.abcStatic();
		

	}

}
abstract class Abs implements Intf1{
	int a;
	
	public Abs(int a) {
		this.a=a;
	}
	
	public abstract void m1();
	
}
class AbsExtend extends Abs{

	public AbsExtend(int a) {
		super(a);
		System.out.println("Constructor of AbsExtend"+ a);
	}

	@Override
	public void m1() {
		// TODO Auto-generated method stub
		System.out.println("m1 method");
		
		
		
	}
	
	
}
//@FunctionalInterface
interface Intf1{
	public void m1();
	default void abc() {
		System.out.println("default method of Interface A");
	}
	public static void abcStatic() {
		System.out.println("Static method of Intf1");
	}
}


