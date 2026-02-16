package com.crud.crud_basic;

import org.springframework.stereotype.Component;

@Component
public class Validator {

    public int divide(int a, int b) throws Exception {
        try {
            return a/b;
        } catch (Exception e) {
            throw new Exception("Arithmetic Validator Failed "+e.getMessage());
        }
    }
}
