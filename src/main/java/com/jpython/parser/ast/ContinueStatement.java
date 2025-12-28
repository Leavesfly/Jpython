package com.jpython.parser.ast;

/**
 * Continue语句
 */
public class ContinueStatement extends Statement {
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitContinueStatement(this);
    }
}
