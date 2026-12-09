package com.crud.crud_basic.oops.abstraction;

public abstract class Vehicle {

    public abstract void start();
    public abstract void stop();

    public void fuel() {
        System.out.println("Vehicle is fueling");
    }

    static  void steering() {
        System.out.println("Vehicle has an steering");
    }
}
