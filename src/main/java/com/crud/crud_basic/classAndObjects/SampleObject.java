package com.crud.crud_basic.classAndObjects;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SampleObject {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "John", "IT", 80000),
                new Employee(2, "David", "IT", 90000),
                new Employee(3, "Sam", "HR", 60000),
                new Employee(4, "Mike", "HR", 75000),
                new Employee(5, "Alex", "IT", 95000),
                new Employee(6, "Peter", "Finance", 85000),
                new Employee(7, "Robert", "Finance", 70000),
                new Employee(8, "James", "HR", 90000)
        );

        Map<String, List<Employee>> employeesByDepartment = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));

        employeesByDepartment.forEach((department, departmentEmployees) ->
                departmentEmployees.stream()
                        .sorted((first, second) -> Integer.compare(second.getSalary(), first.getSalary()))
                        .skip(1)
                        .findFirst()
                        .ifPresent(employee -> System.out.println(
                                department + ": " + employee.getName() + " ($" + employee.getSalary() + ")"
                        ))
        );

    }

}