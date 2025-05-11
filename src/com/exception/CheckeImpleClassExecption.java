package com.exception;

public class CheckeImpleClassExecption {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CheckeImpleClassExecption e=new CheckeImpleClassExecption();
		e.testCheckException();
		

	}
	public void testCheckException() {
		try {
			throw new CheckedException("Shamim");
			
		}
		catch (Exception e) {
			// TODO: handle exception
		}
		
		//throw new CheckedException();
	}

}
