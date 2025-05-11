package com.cloning;

public class CloneService {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		CloneStudent cloneStudent=new CloneStudent();
		cloneStudent.setSid(101);
		cloneStudent.setSname("Shamim");
		
		try {
			CloneStudent cloneStudent2=(CloneStudent) cloneStudent.clone();
			cloneStudent2.setSname("Mohan");
			System.out.println(cloneStudent2.getSid());
			System.out.println(cloneStudent2.getSname());
			System.out.println(cloneStudent.getSname());
			
		} catch (CloneNotSupportedException e) {

			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
}
