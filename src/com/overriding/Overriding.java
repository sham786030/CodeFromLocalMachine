package com.overriding;

import java.io.IOException;

public class Overriding {

	public static void main(String[] args){
		// TODO Auto-generated method stub
		A a=new B();
		a.display();
		A a1=new A();
		a1.display();
		B b=new B();
		b.dispaly();
		//A1 interfaceA1= new A();
		

	}

}
class A{
	
	public void display(){
		
		System.out.println("A Display()");
	}
}
class B extends A implements A1,B1{
	
	
	public void display(){
		
		System.out.println("B display()");
	}

	@Override
	public void dispaly(){
		// TODO Auto-generated method stub
		
	}
	
	

}
interface A1{
	public void dispaly() throws IOException;
}
interface B1{
	public void dispaly();
	
}