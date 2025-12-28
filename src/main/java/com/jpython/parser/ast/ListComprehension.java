package com.jpython.parser.ast;

/**
 * 列表推导式
 */
public class ListComprehension extends Expression {
    private final Expression element;
    private final String variable;
    private final Expression iterable;
    private final Expression condition;
    
    public ListComprehension(Expression element, String variable, Expression iterable, Expression condition) {
        this.element = element;
        this.variable = variable;
        this.iterable = iterable;
        this.condition = condition;
    }
    
    public Expression getElement() {
        return element;
    }
    
    public String getVariable() {
        return variable;
    }
    
    public Expression getIterable() {
        return iterable;
    }
    
    public Expression getCondition() {
        return condition;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitListComprehension(this);
    }
}
