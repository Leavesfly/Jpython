package com.jpython.parser.ast;

/**
 * 字符串字面量
 */
public class StringLiteral extends Expression {
    private final String value;
    
    public StringLiteral(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitStringLiteral(this);
    }
}
