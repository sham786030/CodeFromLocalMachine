package com.overriding;

public class ConstructorOverloa {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A11 a11=new B11();
		B11 b11=new B11();
		a11.a11();
		int c=0;
		c=a11.a1+b11.b11;
		System.out.println("C : "+c);

	}

}
class A11{
	int a1=20;
	A11(){
		
		System.out.println("const A11");
		
	}
	protected int a11() {
		System.out.println("method a11");
		return 1;
	}
	static {
		System.out.println("static block of a11");
	}
	{
		System.out.println("instance block of A11");
	}
}
class B11 extends A11{
	int b11=10;
	B11(){
		System.out.println("const B11");
	}
	public int a11() {
		
		System.out.println("Inside B11 of m11()");
		return 1;
	}
	static {
		System.out.println("static block of b11");
	}
	{
		System.out.println("instance block of B11");
	}
	
	
}
