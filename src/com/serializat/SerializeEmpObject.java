package com.serializat;

import java.io.*;

public class SerializeEmpObject {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			//Object serializatio started
			ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream("Employee.ser"));
			Employee emp=new Employee();
			emp.setEmpid(101);
			emp.setEmpname("shamim");
			emp.setSalary(100000);
			emp.setUid("Uid1");
			emp.setPassword("password@1");
			oos.writeObject(emp);
			
			
			System.out.println("Object Serialized succesfully");
			//Object serialization ended
			
			ObjectInputStream ois=new ObjectInputStream(new FileInputStream("Employee.ser"));
			try {
				//Employee object deserialazation started
				Employee empOis= (Employee) ois.readObject();
				System.out.println(empOis.getEmpid());
				System.out.println(empOis.getEmpname());
				System.out.println(empOis.getSalary());
				System.out.println(empOis.getUid());
				System.out.println(empOis.getPassword());
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
