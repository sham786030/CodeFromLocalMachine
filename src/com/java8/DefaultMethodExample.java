package com.java8;

public class DefaultMethodExample implements DefaultMethodInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		DefaultMethodExample defaultMethodExample= new DefaultMethodExample();
		defaultMethodExample.m1();
		defaultMethodExample.m2();
		DefaultMethodInterface defaultMethodInterface= new DefaultMethodExample();
		defaultMethodInterface.m1();
		defaultMethodInterface.m2();
		

	}
	public void m1()
	{
		System.out.println("inside m1 method");
	}
	@Override
	public void m2() {
		// TODO Auto-generated method stub
		System.out.println("inside m2 method");
		
	}

}

interface DefaultMethodInterface
{
	
  default void m1() {
	  System.out.println("Inside DefaultMethodInterface");
  }
  public void m2();
  
}

interface DefaultMethodInterface2
{
	
  default void m1() {
	  System.out.println("Inside DefaultMethodInterface");
  }
  public void m2();
  
}
