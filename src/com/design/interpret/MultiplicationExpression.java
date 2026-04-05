package com.design.interpret;

class MultiplicationExpression implements Expresssion {
    private Expresssion left;
    private Expresssion right;

    public MultiplicationExpression(Expresssion left, Expresssion right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public int interpret() {
        return left.interpret() * right.interpret();
    }
}

