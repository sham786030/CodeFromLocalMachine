package com.thread;

public class ThreadEx implements Runnable {
int a;

	public ThreadEx(int a) {
	super();
	this.a = a;
}

	public void m1() {
		System.out.println("m1(): "+a);
		
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		m1();
		
	}
	
}
