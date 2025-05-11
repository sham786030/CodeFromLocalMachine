package com.cloning;

public class DepartmentDeepClone implements Cloneable {
	

	String empId;
		String grade;
	    String designation;
	    
	    public DepartmentDeepClone(String empId, String grade, String designation) {
			super();
			this.empId = empId;
			this.grade = grade;
			this.designation = designation;
		}
	    @Override
		protected Object clone() throws CloneNotSupportedException {
			// TODO Auto-generated method stub
			return super.clone();
		}

}
