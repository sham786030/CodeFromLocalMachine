package com.java8;

public class LamdaExpression {

	int x=20;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		LamdaExpression expression=new LamdaExpression();
		expression.m2();
		

	}
	public void m2() {
		
		int y=100;
		x=200;
		//Local variable y defined in an enclosing scope must be final or effectively final
		//y=300;
		Interf interf=()->{
			System.out.println("x: "+x);
			
			System.out.println("y: "+y);
		};
	interf.m1();
		
	}

}
interface Interf{
	
	public void m1();
}
