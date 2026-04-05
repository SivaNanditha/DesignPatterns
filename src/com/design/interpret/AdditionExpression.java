package com.design.interpret;

public class AdditionExpression implements Expresssion{
	
	private Expresssion left;
	private Expresssion right;
	
	
	public AdditionExpression(Expresssion left, Expresssion right) {
		this.left = left;
		this.right = right;
	}


	@Override
	public int interpret() {
		
		return left.interpret() + right.interpret();
	}
	
	

}
