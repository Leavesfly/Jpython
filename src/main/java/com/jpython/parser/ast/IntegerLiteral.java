package com.jpython.parser.ast;

/**
 * 整数字面量
 */
public class IntegerLiteral extends Expression {
    private final long value;
    
    public IntegerLiteral(long value) {
        this.value = value;
    }
    
    public long getValue() {
        return value;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitIntegerLiteral(this);
    }
}
