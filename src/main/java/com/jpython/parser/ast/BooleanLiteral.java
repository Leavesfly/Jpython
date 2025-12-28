package com.jpython.parser.ast;

/**
 * 布尔字面量
 */
public class BooleanLiteral extends Expression {
    private final boolean value;
    
    public BooleanLiteral(boolean value) {
        this.value = value;
    }
    
    public boolean getValue() {
        return value;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitBooleanLiteral(this);
    }
}
