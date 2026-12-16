package com.crud.crud_basic.oops.classAndObjects;

import java.util.*;
import java.util.stream.Collectors;

import static java.util.Collections.frequency;

public class SampleObject {

    public static void main(String[] args) {

        /*List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "IT", 80000),
                new Employee(2, "David", "IT", 90000),
                new Employee(3, "Sam", "HR", 60000),
                new Employee(4, "Mike", "HR", 75000),
                new Employee(5, "Alex", "IT", 95000),
                new Employee(6, "Peter", "Finance", 85000),
                new Employee(7, "Robert", "Finance", 70000),
                new Employee(8, "James", "HR", 90000)
        );*/
        //Filter Operation
        List<Integer> numbers = Arrays.asList(10, 20, 30, 20, 40, 10, 50, 30);
        //numbers.stream().filter(e -> (e%2==0)).sorted().collect(Collectors.toList()).forEach(System.out::println);
        /*Set<Integer> result = new HashSet<>();
        numbers.stream().map(n -> n/2)
                .filter(n -> !result.add(n))
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);*/

        numbers.stream().distinct()
                .filter(n -> Collections.frequency(numbers, n) > 1)
                .collect(Collectors.toList())
                .forEach(System.out::println);

        //Map Operation
        /*List<Integer> numbers = Arrays.asList(10, 20, 30, 20, 40, 10, 50, 30);
        numbers.stream().map(p -> p*2).collect(Collectors.toList()).forEach(System.out::println);*/

        //Terminal Operation
        /*List<Integer> values = Arrays.asList(1, 4, 5, 2, 77, 33, 67, 87, 90, 54, 11, 12, 69, 67, 67, 11, 12);
        List<Integer> finalData = values.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        finalData.forEach(System.out::println);*/



    }

}