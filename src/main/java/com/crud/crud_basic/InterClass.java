package com.crud.crud_basic;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class InterClass {

    @Autowired
    private Validator validator;

    public int passMethod(int a, int b) throws Exception {
        try {
            return validator.divide(a, b);
        } catch (Exception ex) {
            throw new Exception(ex.getMessage());
        }
    }
}
