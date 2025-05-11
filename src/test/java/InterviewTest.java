package test.java;

import java.util.HashMap;
import java.util.Map;

public class InterviewTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.out.println(null);
		Parent p=new Parent();
		p.m1();
		Child ch1=new Child();
		ch1.m1();
		Parent p1=new Child();
		p1.m1();
		
		
		//StringBuilder equal method test
		String str=new String("Java1");
		StringBuilder sb=new StringBuilder("Java");
		StringBuilder sb1=new StringBuilder("Java");
		StringBuilder sb2=new StringBuilder();
		System.out.println(sb.equals(sb1));
		System.out.println("Reverse StringBuilder: "+sb.reverse());
		System.out.println(sb==sb1);
		StringBuffer sbf=new StringBuffer("java10");
		StringBuffer sbf1=new StringBuffer("java");
		StringBuffer sbf2=new StringBuffer();
		System.out.println("Reverse StringBuffer: "+sbf.reverse());
		System.out.println(sbf.equals(sbf1));
		System.out.println(sb.equals(sbf));
		System.out.println("stringBuffer Capacity: "+sbf.capacity());
		System.out.println("stringBuilder Capacity: "+sb2.capacity());
		System.out.println("stringBuffer length: "+sbf.length());
		System.out.println("stringBuilder length: "+sb2.length());
		
		//System.out.println("string Capacity: "+str.);
		//HashMap testing 
		Map hashMap=new HashMap();
		hashMap.put(1, "A");
		hashMap.put(2, "B");
		hashMap.put(1, "D");
		System.out.println("HashMap Valyes: "+hashMap);
		

	}

}

class Parent{
	public void m1() {
		System.out.println("Parent m1");
	}
}
class Child extends Parent
{
	public void m1() {
		System.out.println("Child m1");
		super.m1();
	}
	
	
}
