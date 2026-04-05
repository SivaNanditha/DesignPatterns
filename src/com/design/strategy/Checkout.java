package com.design.strategy;

public class Checkout {
	private DiscountStrategy discountStrategy;

	public Checkout(DiscountStrategy discountStrategy) {
		this.discountStrategy = discountStrategy;
	}

	public double calculateFinalPrice(double price) {
		return discountStrategy.applyDiscount(price);
	}
}
