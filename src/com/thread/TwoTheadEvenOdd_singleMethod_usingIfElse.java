package com.thread;

public class TwoTheadEvenOdd_singleMethod_usingIfElse {
    public static void main(String[] args) {
          Runnable r = new EvenOddTwoThreadExaple();
          new Thread(r, "Thread1").start();
          new Thread(r, "Thread2").start();
    }
}
