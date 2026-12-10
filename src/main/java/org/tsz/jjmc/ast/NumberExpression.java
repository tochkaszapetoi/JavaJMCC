package org.tsz.jjmc.ast;

public class NumberExpression implements Expression {
    private final double val;
    public NumberExpression(double val) {
        this.val = val;
    }
    @Override
    public double eval() {
        return val;
    }
}
