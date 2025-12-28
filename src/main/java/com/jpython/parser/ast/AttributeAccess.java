package com.jpython.parser.ast;

/**
 * 属性访问 obj.attr
 */
public class AttributeAccess extends Expression {
    private final Expression object;
    private final String attribute;
    
    public AttributeAccess(Expression object, String attribute) {
        this.object = object;
        this.attribute = attribute;
    }
    
    public Expression getObject() {
        return object;
    }
    
    public String getAttribute() {
        return attribute;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitAttributeAccess(this);
    }
}
