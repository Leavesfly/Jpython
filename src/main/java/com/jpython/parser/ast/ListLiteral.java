package com.jpython.parser.ast;

import java.util.List;

/**
 * 列表字面量
 */
public class ListLiteral extends Expression {
    private final List<Expression> elements;
    
    public ListLiteral(List<Expression> elements) {
        this.elements = elements;
    }
    
    public List<Expression> getElements() {
        return elements;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitListLiteral(this);
    }
}
