package com.hascodeEqual;

public class EmployeeService {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp1=new Employee(101, "Suman", 10000);
		Employee emp2=new Employee(101, "Suman", 10000);
		System.out.println("hashcode of emp1 : "+emp1.hashCode());
		System.out.println("hashcode of emp2 : "+emp2.hashCode());
		System.out.println("emp1==emp2 "+(emp1==emp2));
		System.out.println("emp1.equals(emp2) "+emp1.equals(emp2));

	}

}
