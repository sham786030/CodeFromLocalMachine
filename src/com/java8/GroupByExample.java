package com.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByExample {
    public static void main(String[] args, String salary) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30, 5000),
            new Employee("Bob", 25, 4000),
            new Employee("Charlie", 30, 5000),
            new Employee("David", 25, 4500),
            new Employee("Eve", 30, 6000),
            new Employee("Frank", 25, 4000)
        );

        Map<Integer, Map<Double, List<Employee>>> grouped =
            employees.stream()
                     .collect(Collectors.groupingBy(
                         Employee::getAge,
                         Collectors.groupingBy(Employee::getSalary)
                     ));
        //Groub by Employee name and salary
        Map<String, Map<Double, List<Employee>>> groupByNameSlary= employees.stream().collect(Collectors.groupingBy(Employee::getName,Collectors.groupingBy(Employee::getSalary)));

        //Print the result
        
		groupByNameSlary.forEach(name, salaryMap) -> {
        	System.out.println("Name "+name);
        	salaryMap.forEach((salary empList) -> {
                System.out.println("  Salary: " + salary);
                empList.forEach(e -> System.out.println("    " + e));
            });
        // Print the result
        grouped.forEach((age, salaryMap) -> {
            System.out.println("Age: " + age);
            salaryMap.forEach((salary, empList) -> {
                System.out.println("  Salary: " + salary);
                empList.forEach(e -> System.out.println("    " + e));
            });
        });
    }
}