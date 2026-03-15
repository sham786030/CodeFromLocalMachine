package com.interview;

import com.collection.Employee;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class FindNthSalaryFromEmployeeObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Find N th Salary from Employee Object
		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(new Employee("John", 5000));
		employeeList.add(new Employee("Jane", 7000));
		employeeList.add(new Employee("Doe", 6000));
		employeeList.add(new Employee("Alice", 8000));
		employeeList.add(new Employee("Bob", 4000));
		employeeList.add(new Employee("Charlie", 9000));
		employeeList.add(new Employee("Eve", 3000));
		employeeList.add(new Employee("Frank", 2000));
		employeeList.add(new Employee("Grace", 1000));
		employeeList.add(new Employee("Hank", 11000));
		
		// Find top 3 employees with highest salary
        List<Employee> top3 = employeeList.stream()
            .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
            .limit(3)
            .collect(Collectors.toList());
        System.out.println("Top 3 Employees with highest salary:");
        top3.forEach(emp -> System.out.println(emp.getEmpname() + " - " + emp.getSalary()));
	}

}
