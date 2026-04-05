package com.design.iterator;

public class NameRepositiry implements CreateIterator {

	@Override
	public Iterator createIterator() {
	return new NameIterator();
	
	}
	
	

}
