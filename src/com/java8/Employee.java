package com.java8;

class Employee {
    private String name;
    private Integer age;
    private double salary;

    // Constructor
    public Employee(String name, int i, double salary) {
        this.name = name;
        this.age = i;
        this.salary = salary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public Integer getAge() {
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

