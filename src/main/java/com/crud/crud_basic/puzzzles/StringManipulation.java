package com.crud.crud_basic.puzzzles;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StringManipulation {

    public static void main(String[] args) {

        List<String> input = Arrays.asList("Praveenraj", "Logic",
                "programm", "style", "execution", "America", "youtube", "StringValues");

        input.stream().map(String::toUpperCase).sorted().forEach(System.out::println);
    }

}
