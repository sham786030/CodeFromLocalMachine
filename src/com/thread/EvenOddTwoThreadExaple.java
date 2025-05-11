package com.thread;




class EvenOddTwoThreadExaple implements Runnable {

    int i = 1;

    public void run() {

          while (i < 10) {
                 synchronized (this) {
                       if (Thread.currentThread().getName().equals("Thread1")) {
                              if (i % 2 == 1) { // odd
                                    System.out.println(i++ + " ,p1.1, " + Thread.currentThread().getName());
                                    try {
                                           Thread.sleep(10);
                                    } catch (InterruptedException e) {
                                           // TODO Auto-generated catch block
                                        e.printStackTrace();
                                    }
                                    notify();
                              } else {
                                    try {
                                           wait();
                                        System.out.println(i++ + " ,p1.2, " + Thread.currentThread().getName());
                                           notify();
                                    } catch (InterruptedException e) {
                                           // TODO Auto-generated catch block
                                        e.printStackTrace();
                                    }
                              }
                       } else if (Thread.currentThread().getName().equals("Thread2")) {
                              if (i % 2 == 0) { // even
                                    System.out.println(i++ + " ,p2.1, " + Thread.currentThread().getName());
                                    notify();
                              } else {
                                    try {
                                           wait();
                                        System.out.println(i++ + " ,p2.2, " + Thread.currentThread().getName());
                                            notify();
                                    } catch (InterruptedException e) {
                                           // TODO Auto-generated catch block
                                        e.printStackTrace();
                                    }
                              }
                       }
                 }
          }
    }

}

