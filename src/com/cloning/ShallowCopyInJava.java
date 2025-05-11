package com.cloning;

public class ShallowCopyInJava {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Department dept=new Department("1", "A", "Software Engineer");
		EmplyeeShallowClone emp1=new EmplyeeShallowClone(1, "Shamim", dept);
		EmplyeeShallowClone emp2 = null;
		 
        try {
            // Creating a clone of emp1 and assigning it to emp2
 
            emp2 = (EmplyeeShallowClone) emp1.clone();
        } catch (CloneNotSupportedException e) {
            e.printStackTrace();
        }
        System.out.println(emp1.hashCode()+" "+emp2.hashCode());
        // Printing the designation of 'emp1'
        emp1.dept.designation="Sr. Software Engineer";
        System.out.println(emp1.dept.designation); // Output : Software Engineer
 
        // Changing the designation of 'emp2'
 
        emp2.dept.designation = "Director";
 
        // This change will be reflected in original Employee 'emp1'
 
        System.out.println(emp1.dept.designation); // Output : Director

	}

}
