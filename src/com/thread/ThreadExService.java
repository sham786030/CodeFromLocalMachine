package com.thread;

 class ThreadExService {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ThreadEx  ex=new ThreadEx(20);
		Thread th=new Thread(ex);
		th.start();
	}

}
