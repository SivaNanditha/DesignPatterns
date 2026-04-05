package com.design.builder;

public class Main {
    public static void main(String[] args) {
        //Using builder we have created the object and we as implementer of builder pattern need to assure that this is not inconsistent object.
        Burger burger = new Burger.BurgerBuilder() //constructor call of static inner class to create object of that class
                .mayonese(true)
                .onion(false)
                .egg(false)
                .extraCheese(true)
                .size("LARGE")
                .build();
    }
}
