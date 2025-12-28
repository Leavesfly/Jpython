package com.jpython.parser.ast;

/**
 * 标识符
 */
public class Identifier extends Expression {
    private final String name;
    
    public Identifier(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitIdentifier(this);
    }
}
