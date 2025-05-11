package com.waysOfObjectCreation;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class ObjectCreation {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
	//By Using new operator
		Employee employee=new Employee();
		System.out.println(employee.hashCode());
		employee.setName("Shamim1");
		System.out.println(employee.hashCode());
	//By Using newInstance Method	
		Employee emp2 = Employee.class.newInstance();
		emp2.setName("Shamim2");
		System.out.println(emp2.hashCode());
		
	//By Using Constructure
		// By using Constructor class's newInstance() method
        Constructor<Employee> constructor = Employee.class.getConstructor();

		
        Employee emp3 = constructor.newInstance();
        emp3.setName("Yogesh");
        System.out.println(emp3 + ", hashcode : " + emp3.hashCode());
        // By using clone() method
        Employee emp4 = (Employee) emp3.clone();
        emp4.setName("Atul");
        System.out.println(emp4 + ", hashcode : " + emp4.hashCode());
        // By using Deserialization
        // Serialization
        ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data.obj"));
        out.writeObject(emp4);
        out.close();
        //Deserialization
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.obj"));
        Employee emp5 = (Employee) in.readObject();
        in.close();
        emp5.setName("Akash");
        System.out.println(emp5 + ", hashcode : " + emp5.hashCode());

	}

}
