package com.design.flyweight;

class ConcreteCharacter implements Glyph {
    private char symbol; // intrinsic (shared)

    public ConcreteCharacter(char symbol) {
        this.symbol = symbol;
    }

    @Override
    public void display(int position) {
        System.out.println(symbol + " at position " + position);
    }

	@Override
	public String toString() {
		return "ConcreteCharacter [symbol=" + symbol + "]";
	}
    
    
}