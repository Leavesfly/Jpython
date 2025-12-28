package com.jpython.parser.ast;

/**
 * Break语句
 */
public class BreakStatement extends Statement {
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitBreakStatement(this);
    }
}
