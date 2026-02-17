package com.crud.crud_basic;

import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class Validator {

    public int divide(int a, int b) throws Exception {
        try {
            return a/b;
        } catch (ArithmeticException e) {
            throw new ArithmeticException("Arithmetic Validator Failed "+e.getMessage());
        } catch (Exception t) {
            throw new IOException("General Validator Failed "+t.getMessage());
        }
    }
}
