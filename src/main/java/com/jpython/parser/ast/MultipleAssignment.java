package com.jpython.parser.ast;

import java.util.List;

/**
 * 多重赋值
 */
public class MultipleAssignment extends Statement {
    private final List<String> targets;
    private final Expression value;
    
    public MultipleAssignment(List<String> targets, Expression value) {
        this.targets = targets;
        this.value = value;
    }
    
    public List<String> getTargets() {
        return targets;
    }
    
    public Expression getValue() {
        return value;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitMultipleAssignment(this);
    }
}
