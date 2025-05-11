package com.thread;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class CallableIntfUseService {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CallableIntfUse callableIntfUse=new CallableIntfUse();
		ExecutorService executorService=Executors.newFixedThreadPool(10);
		 //executorService.shutdownNow();
		executorService.submit(new ThreadEx(30));
		Future  future=executorService.submit(callableIntfUse);
		try {

		 Emp emp= (Emp)future.get();

			System.out.println("id: "+emp.getId());
			System.out.println("Name: "+emp.getName());
			System.out.println("isShudDown: "+executorService.isShutdown());
			System.out.println("isTerminated: "+executorService.isTerminated());
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (ExecutionException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
