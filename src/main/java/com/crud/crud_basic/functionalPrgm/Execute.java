package com.crud.crud_basic.functionalPrgm;

import java.util.Arrays;

public class Execute  {

    public static void main(String[] args) {
        /*Calculator value = (a, b) -> a + b;
        System.out.println("Addition: " + value.calculate(10, 20));*/

        String[] names = {"Java", "Spring", "SQL"};
        Arrays.asList(names).forEach(n -> System.out.println(n));
    }

}
