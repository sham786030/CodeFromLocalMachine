package com.string;

public class StringOper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1=new String("Shamim");
		s1.concat("abc");

		System.out.println(s1);
		StringBuffer sb=new StringBuffer("Shamim");
		sb.append("abc");
		System.out.println("sb: "+sb);
		StringBuilder stb=new StringBuilder("Shamimabc");
		StringBuilder stb1=new StringBuilder("Shamimabc");
		//stb.append("abc");
		System.out.println("stb: "+stb);
		System.out.println(stb1.equals(stb));
		if(stb1.equals(stb)) {
			System.out.println("equal");
			//System.out.println(stb1.equals(stb));
		}
		else
			System.out.println("not equal");
	
		sb.ensureCapacity(10);
		String str="Shamim";
		
		String str2=new String("Shamim");
		//str2=str2.intern();
		System.out.println("Check : "+(str==str2));

	}

}
