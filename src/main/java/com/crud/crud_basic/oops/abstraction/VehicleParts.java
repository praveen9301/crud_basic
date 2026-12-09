package com.crud.crud_basic.oops.abstraction;

public interface VehicleParts {

    void Tyre();

    default void Engine() {
        System.out.println("Vehicle has an engine");
    }

    static void  Car() {
        System.out.println("Vehicle has an car");
    }

}
