package com.singletonExample;

//Singleton implementation
class Singleton1 {
 private static Singleton1 instance;

 // Private constructor to prevent external instantiation
 private Singleton1() {}

 // Method to get the singleton instance
 public static Singleton1 getInstance() {
     if (instance == null) {
         // Thread-safe way to create the instance
         synchronized (Singleton.class) {
             if (instance == null) {
                 instance = new Singleton1();
             }
         }
     }
     return instance;
 }
}

//Doubleton implementation
class Doubleton {
 private static Doubleton instance1;
 private static Doubleton instance2;
 private static int counter = 0;

 // Private constructor to prevent external instantiation
 private Doubleton() {}

 // Method to get the doubleton instance
 public static Doubleton getInstance() {
     counter++;
     if (counter % 2 == 1) {
         if (instance1 == null) {
            synchronized (Doubleton.class) {
                if(instance1 == null) {
                    instance1 = new Doubleton();
                }
            }
         }
         return instance1;
     } else {
         if (instance2 == null) {
             synchronized (Doubleton.class) {
                if(instance2 == null) {
                    instance2 = new Doubleton();
                }
            }
         }
         return instance2;
     }
 }
}

public class Main {
 public static void main(String[] args) {
     // Singleton test
     Singleton singleton1 = Singleton.getInstance();
     Singleton singleton2 = Singleton.getInstance();
     System.out.println("Singleton instances are the same: " + (singleton1 == singleton2));

     // Doubleton test
     Doubleton doubleton1 = Doubleton.getInstance();
     Doubleton doubleton2 = Doubleton.getInstance();
     Doubleton doubleton3 = Doubleton.getInstance();
     Doubleton doubleton4 = Doubleton.getInstance();
     System.out.println("Doubleton instances 1 and 2 are the same: " + (doubleton1 == doubleton3));
     System.out.println("Doubleton instances 3 and 4 are the same: " + (doubleton2 == doubleton4));
     System.out.println("Doubleton instances 1 and 4 are different: " + (doubleton1 != doubleton4));
 }
}
