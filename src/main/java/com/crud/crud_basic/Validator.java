package com.crud.crud_basic;

import org.springframework.stereotype.Component;

@Component
public class Validator {

    public int divide(int a, int b) {
        try {
            return a/b;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Arithmetic Validator Failed "+e.getMessage());
        } catch (NullPointerException ex) {
            throw new NullPointerException("IO Validator Failed "+ex.getMessage());
        }
    }
}
