package com.exception;

public class ExceptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ExceptionHandling exceptionHandling=new ExceptionHandling();
		exceptionHandling.wrapException("wrap");
       try {
    	   throw new CustomException("My custom exception");
       }
       catch(Exception e) {
    	   e.printStackTrace();
       }
	}
	
	private void wrapException(String input) {
		try {
			// do something
		} catch (NumberFormatException e) {
			try {
				throw new CustomException("A message that describes the error.");
			} catch (CustomException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		}
	}

}
class CustomException extends Exception
{
	public CustomException(String s) {
		// TODO Auto-generated constructor stub
		super(s);
	}
}

class RuntimeException1 extends  RuntimeException{
	
	public RuntimeException1(String s) {
		// TODO Auto-generated constructor stub
		super();
	}
	
	private static final long serialVersionUID = -8460356990632230194L;
	
}
