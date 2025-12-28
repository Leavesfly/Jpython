package com.jpython.parser.ast;

/**
 * 赋值语句
 */
public class Assignment extends Statement {
    private final String target;
    private final Expression value;
    
    public Assignment(String target, Expression value) {
        this.target = target;
        this.value = value;
    }
    
    public String getTarget() {
        return target;
    }
    
    public Expression getValue() {
        return value;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitAssignment(this);
    }
}
