package com.jpython.parser.ast;

import java.util.List;

/**
 * 函数调用
 */
public class FunctionCall extends Expression {
    private final Expression function;
    private final List<Expression> arguments;
    
    public FunctionCall(Expression function, List<Expression> arguments) {
        this.function = function;
        this.arguments = arguments;
    }
    
    public Expression getFunction() {
        return function;
    }
    
    public List<Expression> getArguments() {
        return arguments;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitFunctionCall(this);
    }
}
