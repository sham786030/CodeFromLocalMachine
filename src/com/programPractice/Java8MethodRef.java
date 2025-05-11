package com.programPractice;

public class Java8MethodRef {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Runnable r=Java8MethodRef::method;//Calling Static method reference
		//Runnable r=InstaMethodRef::method;//Calling Static method reference
		InstaMethodRef instaMethodRef=new InstaMethodRef();
		//Runnable r=instaMethodRef::instMethod;//Calling instance method reference
		Runnable r=instaMethodRef::instMethod;//Calling instance method reference
		Thread t=new Thread(r);
		t.start();
		
		
      
	}
	
	public static void method() {
		
		for(int i=0;i<5;i++)
			System.out.println("Thred: "+i);
	}

}
class InstaMethodRef{
	
	public void instMethod() {
		System.out.println("InstaMethodRef of instMethod");
		
	}
   public static void method() {
		System.out.println("InstaceMthodRef class instanceMethod()");
		
	}
	
}
