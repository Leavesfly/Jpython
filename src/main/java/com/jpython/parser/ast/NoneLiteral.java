package com.jpython.parser.ast;

/**
 * None字面量
 */
public class NoneLiteral extends Expression {
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitNoneLiteral(this);
    }
}
