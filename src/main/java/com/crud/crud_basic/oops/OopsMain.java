package com.crud.crud_basic.oops;

import com.crud.crud_basic.oops.abstraction.Car;
import com.crud.crud_basic.oops.abstraction.Vehicle;
import com.crud.crud_basic.oops.inheritance.*;

import java.util.HashMap;
import java.util.Map;

public class OopsMain {

    public static void main(String[] args) {

        Map<String,Integer> mapVar = new HashMap<>();
        mapVar.put("Praveenraj", 1);
        mapVar.put("John", 2);
        mapVar.put("Jane", 3);
        mapVar.put("Praveenraj", 4);

        for (String key : mapVar.keySet()) {
            System.out.println("Key: "+key + " -- Hash: " +Math.abs(key.hashCode())+" -- Index "
                    +Math.abs(key.hashCode())%(16-1));
        }
    }
}
