package com.java8;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class GroupByExample {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", 30, 5000),
            new Employee("Bob", 25, 4000),
            new Employee("Charlie", 30, 5000),
            new Employee("David", 25, 4500),
            new Employee("Eve", 30, 6000),
            new Employee("Frank", 25, 4000)
        );

        
        Map<Double, Map<Integer, List<Employee>>> groupBySalary= employees.stream().collect(Collectors.groupingBy(Employee:: getSalary,Collectors.groupingBy(Employee:: getAge)));
        
        //print the above result
        
        
        for (Map.Entry<Double, Map<Integer, List<Employee>>> salaryEntry : groupBySalary.entrySet()) {
            Double salary = salaryEntry.getKey();
            Map<Integer, List<Employee>> ageMap = salaryEntry.getValue();

            for (Map.Entry<Integer, List<Employee>> ageEntry : ageMap.entrySet()) {
                Integer age = ageEntry.getKey();
                List<Employee> employeeList = ageEntry.getValue();

                // Accessing the list of employees
                System.out.println("Salary " + salary + " | Age " + age + " | Count: " + employeeList.size());
            }
        }
        Long countOfTotalEmployee=employees.stream().distinct().collect(Collectors.counting());
		System.out.println("Count of Employee : "+countOfTotalEmployee.doubleValue());
		
		//Find the Highest salary of above employee list.
		Optional<Employee> maxSalry=employees.stream().max(Comparator.comparingDouble(Employee::getSalary));
		System.out.println("Employee which has highest salary: "+maxSalry.get());
		
		//Make average salary
		
		Double  averageAge=employees.stream().collect(Collectors.averagingDouble(Employee::getAge));
		System.out.println("Average Age of Employee : "+averageAge);
		
		//Example on Partition by
		
		Map<Boolean, List<Employee>> partitioned=employees.stream().collect(Collectors.partitioningBy(p->p.getSalary()>5000));
		System.out.println("High Salary (>5k): " + partitioned.get(true));
		System.out.println("Low Salary (<=5k): " + partitioned.get(false));

		
		
		
		/*
		 * Map<Integer, Map<Double, List<Employee>>> grouped = employees.stream()
		 * .collect(Collectors.groupingBy( Employee::getAge,
		 * Collectors.groupingBy(Employee::getSalary) )); //Groub by Employee name and
		 * salary Map<String, Map<Double, List<Employee>>> groupByNameSlary=
		 * employees.stream().collect(Collectors.groupingBy(Employee::getName,Collectors
		 * .groupingBy(Employee::getSalary)));
		 * 
		 * 
		 * //Print the result System.out.println("Grouped by Age and Salary:");
		 * groupByNameSlary.forEach((name, salaryMap) -> { System.out.println("Name: " +
		 * name); salaryMap.forEach((salary, empList) -> {
		 * System.out.println("  Salary: " + salary); empList.forEach(e ->
		 * System.out.println("    " + e)); }); });
		 * 
		 * // Print the result grouped.forEach((age, salaryMap) -> {
		 * System.out.println("Age: " + age); salaryMap.forEach((salary, empList) -> {
		 * System.out.println("  Salary: " + salary); empList.forEach(e ->
		 * System.out.println("    " + e)); }); });
		 */
		 
    }
}