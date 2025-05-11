package com.cloning;

public class EmployeeDeepClone implements Cloneable{
	int id;
	 
    String name;
 
    DepartmentDeepClone dept;

	public EmployeeDeepClone(int id, String name, DepartmentDeepClone dept) {
		super();
		this.id = id;
		this.name = name;
		this.dept = dept;
	}
    
	// Overriding clone() method to create a deep copy of an object.
	 
    protected Object clone() throws CloneNotSupportedException {
        EmployeeDeepClone emp = (EmployeeDeepClone) super.clone();
 
        emp.dept = (DepartmentDeepClone) dept.clone();
 
        return emp;
    }

}
