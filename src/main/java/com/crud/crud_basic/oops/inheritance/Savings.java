package com.crud.crud_basic.oops.inheritance;

public class Savings extends Account {

    public void calculateInterest() {
        System.out.println("Calculating interest for Savings account");
    }

    public static void acct(){
        System.out.println("Account is Child of Savings");
    }
}
