package com.overriding;

public class KeepChildRefToParent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Parent parent=new Child();
		//parent.m1();
		Parent parent=new Parent();
		parent.m1();

	}

}
class Parent{
	
	public void m1() {
		System.out.println("Method from Parent");
	}
}
class Child extends Parent{
	public void m1() throws ArithmeticException {
		int a=10;
		int b=0;
		b=a/0;
		System.out.println("Method from Child");
	}	
}