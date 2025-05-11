package com.cloning;

public class DeepCopyExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		DepartmentDeepClone dept=new DepartmentDeepClone("1", "B", "Manager");
		EmployeeDeepClone emp=new EmployeeDeepClone(1, "Sunny", dept);
		EmployeeDeepClone emp2=null;
		try {
			emp2=(EmployeeDeepClone) emp.clone();
			
		}
		catch(CloneNotSupportedException e) {
			e.printStackTrace();
		}
		emp2.dept.designation="Sr Manager";
		System.out.println(emp.dept.designation);
		System.out.println(emp2.dept.designation);
		
		

	}

}
