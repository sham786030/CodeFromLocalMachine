package com.interf;

public class Interface1ImplClass implements inf1{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=200;
		
		System.out.println(""+inf1.a);

	}

}

interface inf1{
	
	public int a=100;

	//Only public static final are valid
/* private int b=20;
 protected int x=11;
 volatile int y=30;
 transient int z=10;*/
}
