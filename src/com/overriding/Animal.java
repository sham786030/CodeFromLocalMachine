package com.overriding;

	public class Animal {
 
    public void move() {
        // animal moving code...
       System.out.println("Animal is moving");
    }
     void move1() {
        // animal moving code...
    	System.out.println("Animal is moving by moveProtected");
    }

 
    protected void eat() {
        // animal eating code...
    	System.out.println("Animal is eating");
    }
}

