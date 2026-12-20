package com.crud.crud_basic.puzzzles;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class ConvertIntoBinary {

    //Given input number is 25 - convert this number into binary digits
    public static void main(String[] args) {

        int a = 28;
        int b = a;

        List<Integer> result = new ArrayList<>();
        while (b > 1) {
            result.add(b % 2);
            b /= 2;
        }
        result.add(1);

        System.out.println(result);
    }

}
