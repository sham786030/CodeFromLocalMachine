package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GroupingByTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		List<Employee> employees=Arrays.asList(
				new Employee("Shamim", "IT", 50000),
				new Employee("Anas", "IT", 60000),
				new Employee("Sana", "HR", 45000),
				new Employee("Aisha", "HR", 55000),
				new Employee("Ali", "Finance", 70000)
				);
		
	
		
		// Grouping by department and printing employee names
	employees.stream().collect(Collectors.groupingBy(Employee::getAge));
	employees.stream().collect(Collectors.groupingBy(Employee::getAge, Collectors.mapping(Employee::getName, Collectors.toList())));
	// Grouping by department and calculating average salary
	
	employees.stream().collect(Collectors.groupingBy(Employee::getAge, Collectors.averagingDouble(Employee::getSalary)));
	
	

	}

}
