package com.crud.crud_basic.puzzzles;

public class SwapNumbers {

    public static void main(String[] args) {

        int a = 5;
        int b = 8;

        //General Approach
        int temp;
        System.out.println("before: a = "+a+" b = "+b);

        temp = a;
        a = b;
        b = temp;

        System.out.println("After: a = "+a+" b = "+b);

    }



}
