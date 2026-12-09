package com.crud.crud_basic.multithreading;

public class ThreadDemo {

    public static void main(String[] args) {
        MyThread myThread = new MyThread();
        Thread startThread = new Thread(myThread);
        startThread.start();
        System.out.println("Main thread");
    }

}
