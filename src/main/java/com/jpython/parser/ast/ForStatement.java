package com.jpython.parser.ast;

import java.util.List;

/**
 * For语句
 */
public class ForStatement extends Statement {
    private final String variable;
    private final Expression iterable;
    private final List<Statement> body;
    
    public ForStatement(String variable, Expression iterable, List<Statement> body) {
        this.variable = variable;
        this.iterable = iterable;
        this.body = body;
    }
    
    public String getVariable() {
        return variable;
    }
    
    public Expression getIterable() {
        return iterable;
    }
    
    public List<Statement> getBody() {
        return body;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitForStatement(this);
    }
}
