package com.jpython.parser.ast;

import java.util.List;

/**
 * Lambda表达式
 */
public class LambdaExpr extends Expression {
    private final List<String> parameters;
    private final Expression body;
    
    public LambdaExpr(List<String> parameters, Expression body) {
        this.parameters = parameters;
        this.body = body;
    }
    
    public List<String> getParameters() {
        return parameters;
    }
    
    public Expression getBody() {
        return body;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitLambda(this);
    }
}
