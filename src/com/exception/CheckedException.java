package com.exception;

import java.io.IOException;

public class CheckedException  extends IOException{
	
	private String s;

	public CheckedException(String s) {
		this.s=s;
		System.out.println(s);
		// TODO Auto-generated constructor stub
	}

}
