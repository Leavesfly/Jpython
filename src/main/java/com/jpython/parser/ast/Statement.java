package com.jpython.parser.ast;

/**
 * 语句基类
 */
public abstract class Statement extends ASTNode {
    public Statement(int line, int column) {
        super(line, column);
    }
    
    public Statement() {
        super();
    }
}
