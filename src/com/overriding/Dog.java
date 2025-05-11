package com.overriding;

	public class Dog extends Animal {
		
	public static void main(String[] args){
			// TODO Auto-generated method stub
			
			Dog dog=new Dog();
			dog.eat();
			Animal animal=new Animal();
			animal.eat();
			Animal animal2=new Dog();
			animal2.eat();
			animal.move1();
			animal2.move1();
			

		}
 
    public void move() {
        // dog moving code...
    	System.out.println("Dog is moving here");
    }
    protected void move1() {
        // Dog moving code...
    	System.out.println("Animal is moving by movePublic");
    }

 
    protected void eat() {
        // dog eating code...
    	System.out.println("Dog is eating");
    }
    
}

