package com.jpython.parser.ast;

/**
 * 一元运算符
 */
public class UnaryOp extends Expression {
    public enum Operator {
        PLUS, MINUS, NOT
    }
    
    private final Operator operator;
    private final Expression operand;
    
    public UnaryOp(Operator operator, Expression operand) {
        this.operator = operator;
        this.operand = operand;
    }
    
    public Operator getOperator() {
        return operator;
    }
    
    public Expression getOperand() {
        return operand;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitUnaryOp(this);
    }
}
