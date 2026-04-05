package com.design.iterator;

public class IteratorPatternDemo {
	   public static void main(String[] args) {
		      NameRepositiry namesRepository = new NameRepositiry();

		      for(Iterator iter = namesRepository.createIterator(); iter.hasNext();){
		         String name = (String)iter.next();
		         System.out.println("Name : " + name);
		      } 	
		   }
		}


