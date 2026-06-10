package com.crud.crud_basic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class CrudBasicApplication extends Object{

    public static void main(String[] args) {
        SpringApplication.run(CrudBasicApplication.class, args);

        Map<String, Integer> names = new HashMap<>();
        names.put("123455", 1);
        names.put("123456", 2);
        names.put("123457", 3);
        names.put("123458", 4);
        names.put("123459", 5);
        names.put("123460", 6);
        names.put("123461", 7);
        names.put("123462", 8);

        for (String value : names.keySet()) {
            System.out.println("Key: "+value + " -- Hash: " +Math.abs(value.hashCode())+" -- Index "
                    +Math.abs(value.hashCode())%(16-1));
        }
    }

}
