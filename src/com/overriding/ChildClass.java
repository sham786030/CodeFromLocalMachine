package com.overriding;

import java.io.FileNotFoundException;
import java.io.IOException;

public class ChildClass extends ParentClass
{
	public void testMethod() throws FileNotFoundException,RuntimeException
	{
		System.out.println("ParentClass testMethod()");
	}
}
