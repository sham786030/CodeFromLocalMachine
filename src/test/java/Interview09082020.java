package test.java;

public class Interview09082020 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		A a=new A();
		a.m1();

	}

}

class A {

	public void m1() {
		try {

			System.out.println("A");
			m2();
			System.out.println("C");

		} catch (Exception e) {
			System.out.println("D");
		}
	}

	public void m2() {

		try {
			System.out.println("B");
			int i = 10 / 0;
		} finally {
			System.out.println("E");
		}
	}
}