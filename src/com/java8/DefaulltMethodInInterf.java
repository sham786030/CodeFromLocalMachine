package com.java8;
//Duplicate default methods named m1 with the parameters () and () are inherited from the types Interf2 and Interf1
public class DefaulltMethodInInterf implements Interf1,Interf2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DefaulltMethodInInterf defaulltMethodInInterf=new DefaulltMethodInInterf();
		defaulltMethodInInterf.m1();
		defaulltMethodInInterf.m2();
	}
	public void m1() {
		//System.out.println("Inside DefaulltMethodInInterf of m1()");
		Interf1.super.m1();
		//Interf2.super.m1();
		//Interf1.m1();	
	}
	public void m2() {
		System.out.println("DefaulltMethodInInterf of m2");
	}

}

interface Interf1{
  
    default  void m1() {
    	System.out.println("Inside Interf1 m1()");
    }
    public void m2();
}
interface Interf2{
	 default  void m1() {
	    	System.out.println("Inside Interf2 m1()");
	    }
	 public void m2();
}
