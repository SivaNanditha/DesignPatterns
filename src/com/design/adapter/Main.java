package com.design.adapter;

public class Main {
	
	public static void main(String[] args) {
		SwiggyStore ss = new SwiggyStore();
		ss.addItems(new FoodItem());
		ss.addItems(new GroceryAdapter(new GroceryProduct()));
	}

}
