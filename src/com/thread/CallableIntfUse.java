package com.thread;

import java.util.concurrent.Callable;

public class CallableIntfUse  implements Callable<Emp>{

	@Override
	public Emp call() throws Exception {
		// TODO Auto-generated method stub
		Emp emp=new Emp();
		emp.setId(10);
		emp.setName("Shams");
		System.out.println("callable()");
		return emp;
	}

}
