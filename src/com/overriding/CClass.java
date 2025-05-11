package com.overriding;
import com.overriding.AClass;
import com.overriding.BClass;

public class CClass extends BClass{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		CClass cClass=(CClass) new BClass(); 
		//CClass cClass=new CClass();

	}
	public CClass() {
		// TODO Auto-generated constructor stub
		System.out.println("Inside CClass");
	}

}
