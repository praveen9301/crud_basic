package com.crud.crud_basic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class CrudBasicApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrudBasicApplication.class, args);
        System.out.println("This program is Running Successfully");
        System.out.println("Additional text added for testing purpose");
    }

}
