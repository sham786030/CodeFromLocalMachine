package com.exception;

import java.io.IOException;

public class ExceptionWhileOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child3 child3=new Child3();
		
			
				try {
					child3.m1();
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	

	}

}
class Parent{
	
	public void m1() {
		
	}
}
class Parent1{
	public void m1() throws Exception {
		
	}
}
class Child extends Parent{
	
	public void m1() throws RuntimeException{
		
	}
}
class Child1 extends Parent{
	
	public void m1(){
		
	}
}
class Child2 extends Parent{
	
	public void m1() {
		
	}
}

class Child3 extends Parent1{
	
	public void m1() throws RuntimeException,Exception{
		
		System.out.println("Inside Child3 m1() method");
		
	}
}

