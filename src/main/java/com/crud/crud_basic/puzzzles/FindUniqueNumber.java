package com.crud.crud_basic.puzzzles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class FindUniqueNumber {

    public static void main(String[] args) {

        //Question 1: Find the Unique numbers
        List<Integer> inputValues1 = Arrays.asList(10, 20, 30, 55, 66, 555, 10, 20, 30, 95,
                45, 88, 777, 56, 51);

        //Question 2: Find the same numbers
        List<Integer> inputValues2 = Arrays.asList(10, 20, 30, 55, 66, 555, 10, 20, 30, 95,
                45, 88, 777, 56, 51);

        List<Integer> result = inputValues1.stream().filter(e -> e/10 == e%10).toList();

        result.forEach(System.out::println);

    }
}
