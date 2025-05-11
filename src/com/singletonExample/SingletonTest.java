package com.singletonExample;

public class SingletonTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Singleton singletonFirst=Singleton.getInstance();
		Singleton singletonSecond=Singleton.getInstance();
		Singleton2 singleton2=Singleton2.Singleton();
		Singleton2 singleton22=Singleton2.Singleton();
		

	}

}
 class Singleton{
	private static Singleton singleton;
	private Singleton(){
		System.out.println("Inside private constructor");
	}
	public static Singleton getInstance() {
		
		if(singleton==null)
		{
			singleton=new Singleton();
		}
		return singleton;
	}

}
 class Singleton2{
		private static Singleton2 Singleton2 = null;
		private static Singleton2 singleton;
		private Singleton2(){
			System.out.println("Inside private constructor 2");
		}
		public static Singleton2 Singleton() {
			
			if(Singleton2==null)
			{
				Singleton2=new Singleton2();
			}
			return Singleton2;
		}

	}
 