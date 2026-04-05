package com.design.iterator;

public class NameIterator implements Iterator{
	
	public String [] names = {"Robert", "John", "Julie"};
	int index;

	@Override
	public boolean hasNext() {
		if(index<names.length) {
		  return true;
	}
		return false;
	}

	@Override
	public Object next() {
		 if(hasNext()){
	            return names[index++];
	         }
	         return null;
	      }		

}
