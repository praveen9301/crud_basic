package com.crud.crud_basic;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class CrudBasicApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(CrudBasicApplication.class, args);
        try {
            InterClass interClass = context.getBean(InterClass.class);
            System.out.println("Result is : "+interClass.passMethod(3, 0));
        } catch (Exception ex) {
            System.out.println("Exception Occured: " + ex.getMessage());
        }
    }

}
