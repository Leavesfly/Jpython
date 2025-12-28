package com.jpython.parser.ast;

/**
 * Raise语句
 */
public class RaiseStatement extends Statement {
    private final Expression exception;
    
    public RaiseStatement(Expression exception) {
        this.exception = exception;
    }
    
    public Expression getException() {
        return exception;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitRaiseStatement(this);
    }
}
