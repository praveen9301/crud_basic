package com.crud.crud_basic.oops.abstraction;

public class Car extends Vehicle implements VehicleParts {

    @Override
    public void start() {
        System.out.println("Car started using key");
    }

    @Override
    public void stop() {
        System.out.println("Car stopped using brakes");
    }

    @Override
    public void Tyre() {
        System.out.println("Car has 4 tyres");
    }

    static  void steering() {
        System.out.println("Vehicle has an steering");
    }
}
