package com.jpython.parser.ast;

import java.util.List;

/**
 * 元组字面量
 */
public class TupleLiteral extends Expression {
    private final List<Expression> elements;
    
    public TupleLiteral(List<Expression> elements) {
        this.elements = elements;
    }
    
    public List<Expression> getElements() {
        return elements;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitTupleLiteral(this);
    }
}
