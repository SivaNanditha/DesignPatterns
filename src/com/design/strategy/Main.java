package com.design.strategy;

public class Main {
public static void main(String[] args) {
	Checkout checkout = new Checkout(new FestivalDiscount());
	double calculateFinalPrice = checkout.calculateFinalPrice(1000);

System.out.println(calculateFinalPrice);
}
}
