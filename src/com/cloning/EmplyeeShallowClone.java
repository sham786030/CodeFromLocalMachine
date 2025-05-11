package com.cloning;

public class EmplyeeShallowClone implements Cloneable{
	 int id;
	    String name;
	    Department dept;

		public EmplyeeShallowClone(int id, String name, Department dept) {
			super();
			this.id = id;
			this.name = name;
			this.dept = dept;
		}
		 // Default version of clone() method. It creates shallow copy of an object.
		 
	    protected Object clone() throws CloneNotSupportedException {
	        return super.clone();
	    }
}
