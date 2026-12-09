package com.crud.crud_basic;

public class Account {

    public static void main(String[] args) {

        int input = 1245864512;

        while(input>=10) {
            int sum = 0;
            while (input > 0) {
                sum = sum + input % 10;
                input /= 10;
            }
            input = sum;
        }
        System.out.println(input);
    }
}
