package com.jpython.parser.ast;

/**
 * 索引访问 list[index]
 */
public class IndexAccess extends Expression {
    private final Expression object;
    private final Expression index;
    
    public IndexAccess(Expression object, Expression index) {
        this.object = object;
        this.index = index;
    }
    
    public Expression getObject() {
        return object;
    }
    
    public Expression getIndex() {
        return index;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitIndexAccess(this);
    }
}
