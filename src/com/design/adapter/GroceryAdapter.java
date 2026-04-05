package com.design.adapter;

public class GroceryAdapter implements Item {
	
	private GroceryItem item;
	
	public GroceryAdapter(GroceryItem item) {
        this.item = item;
    }

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return item.groceryName();
	}

	@Override
	public String getPrice() {
		// TODO Auto-generated method stub
		return item.groceryPrice();
	}

	@Override
	public String getRestaurantName() {
		// TODO Auto-generated method stub
		return item.groceryStore();
	}

}
