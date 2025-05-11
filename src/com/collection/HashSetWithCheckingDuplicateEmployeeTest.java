package com.collection;

import java.util.HashSet;
import java.util.Set;

public class HashSetWithCheckingDuplicateEmployeeTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee emp=new Employee();
		emp.setEmpid(1);
		emp.setEmpname("Shamim");
		emp.setSalary(1233);
		Employee emp1=new Employee();
		emp1.setEmpid(1);
		emp1.setEmpname("Shamim");
		emp1.setSalary(1234);
		Set<Employee> hashSet=new HashSet<Employee>();
		hashSet.add(emp);
		hashSet.add(emp1);
		//emp1.setSalary(1233);
		
		System.out.println(hashSet);
		System.out.println(hashSet.size());

	}

}
