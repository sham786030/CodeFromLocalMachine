package com.java8;

public class Employee1 {
	 	private String name;
	private int age;
	private double salary;
	private AdditionalInfo additionalInfo;
	

	// Constructor
	public Employee1(String name, int age, double salary) {
		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	// Getters
	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public double getSalary() {
		return salary;
	}

	// toString for printing
	@Override
	public String toString() {
		return name + " (" + salary + ")";
	}

}
