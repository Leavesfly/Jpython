package com.jpython.parser.ast;

/**
 * 表达式基类
 */
public abstract class Expression extends ASTNode {
    public Expression(int line, int column) {
        super(line, column);
    }
    
    public Expression() {
        super();
    }
}
