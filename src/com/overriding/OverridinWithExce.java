package com.overriding;

import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;

public class OverridinWithExce {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

class A33{
	
	public void m1() throws IOException {
		
		System.out.println("A m1()");
	}
}
class B33 extends A33{

public void m1() throws Exception {
		
		System.out.println("B33 m1()");
	}
	
}

class C33 extends A33{
	
public void m1() throws EOFException{
		
		System.out.println("C33 m1()");
		
		// Exception EOFException is not compatible with throws clause in  A33.m1()
	}
}
class D33 extends A33{
	
public void m1() throws EOFException,InterruptedException{
		
		System.out.println("D33 m1()");
		
		// Exception EOFException is not compatible with throws clause in  A33.m1()
	}
}