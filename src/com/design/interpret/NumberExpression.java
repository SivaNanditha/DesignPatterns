package com.design.interpret;

public class NumberExpression implements Expresssion{
	
	private int number;
	
 public NumberExpression(int number) {
	 this.number = number;
 }

	@Override
	public int interpret() {
		return number;
	}
	
	

}
