package com.overriding;

public class AA1 {
	
	AA1 m1()
	{
		return new AA1();
	}
	String m2()
	{
		return new String("m2 from AA1");
	}
	 void abc(int a)
	{
		System.out.println("inside abc method of parameter int");
	}
	 void abc(Integer a)
		{
			System.out.println("inside abc method of parameter Integer");
		}

}
