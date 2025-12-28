package com.jpython.parser.ast;

/**
 * 二元运算符
 */
public class BinaryOp extends Expression {
    public enum Operator {
        ADD, SUB, MUL, DIV, FLOOR_DIV, MOD, POW,
        EQ, NE, LT, GT, LE, GE,
        AND, OR, IS, IN
    }
    
    private final Expression left;
    private final Operator operator;
    private final Expression right;
    
    public BinaryOp(Expression left, Operator operator, Expression right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }
    
    public Expression getLeft() {
        return left;
    }
    
    public Operator getOperator() {
        return operator;
    }
    
    public Expression getRight() {
        return right;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitBinaryOp(this);
    }
}
