package com.overriding;

public class StaticMethodOverid {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A4 a4= new A4();
		A5 a5=new A5();
		A4 a44=new A5();
		a4.m1();
		a5.m1();
		a44.m1();
		/* OutPut
		  	A4 m1()
			A5 m1()
			A4 m1()
		 * */

	}

}
class A4{
	public static void m1() {
		System.out.println("A4 m1()");
	}
	
}
class A5 extends A4{
	public static void m1() {
		System.out.println("A5 m1()");
	}
	
}
