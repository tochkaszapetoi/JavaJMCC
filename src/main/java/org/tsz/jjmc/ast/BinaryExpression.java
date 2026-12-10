package org.tsz.jjmc.ast;

public class BinaryExpression implements Expression {
    private final Expression expr1, expr2;
    private final char type;

    public BinaryExpression(Expression expr1, Expression expr2, char type) {
        this.expr1 = expr1;
        this.expr2 = expr2;
        this.type = type;
    }


    @Override
    public double eval() {
        return switch (type) {
            case '+': yield  expr1.eval()+expr2.eval();
            case '-': yield  expr1.eval()-expr2.eval();
            case '*': yield  expr1.eval()*expr2.eval();
            case '/': yield  expr1.eval()/expr2.eval();
            default:
                throw new IllegalStateException("Unexpected value: " + type);
        };
    }
}
