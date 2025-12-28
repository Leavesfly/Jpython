package com.jpython.parser.ast;

/**
 * 浮点数字面量
 */
public class FloatLiteral extends Expression {
    private final double value;
    
    public FloatLiteral(double value) {
        this.value = value;
    }
    
    public double getValue() {
        return value;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitFloatLiteral(this);
    }
}
