package com.jpython.parser.ast;

/**
 * Pass语句
 */
public class PassStatement extends Statement {
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitPassStatement(this);
    }
}
