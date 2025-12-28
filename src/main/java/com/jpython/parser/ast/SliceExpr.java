package com.jpython.parser.ast;

/**
 * 切片 list[start:end:step]
 */
public class SliceExpr extends Expression {
    private final Expression start;
    private final Expression end;
    private final Expression step;
    
    public SliceExpr(Expression start, Expression end, Expression step) {
        this.start = start;
        this.end = end;
        this.step = step;
    }
    
    public Expression getStart() {
        return start;
    }
    
    public Expression getEnd() {
        return end;
    }
    
    public Expression getStep() {
        return step;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitSlice(this);
    }
}
