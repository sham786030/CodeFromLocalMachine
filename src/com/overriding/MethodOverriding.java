package com.overriding;
public class MethodOverriding {
	public static void main(String[] args) {			
// TODO Auto-generated method stub
		M22 m22=new M33();
		m22.m22();
		m22.m33();		
	}
}
class M22
{
	public void m22() {
		System.out.println("M22 of m22()");
	}
	public void m33() {
		System.out.println("M22 of m33()");
	}
}

class M33 extends M22{
	public void m33() {
		System.out.println("M33 of m33()");
	}
    public void m22() {	
		System.out.println("M33 of m22()");
	}
}
