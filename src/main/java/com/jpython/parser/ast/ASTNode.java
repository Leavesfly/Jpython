package com.jpython.parser.ast;

/**
 * AST节点基类
 */
public abstract class ASTNode {
    private int line;
    private int column;
    
    public ASTNode(int line, int column) {
        this.line = line;
        this.column = column;
    }
    
    public ASTNode() {
        this(0, 0);
    }
    
    public int getLine() {
        return line;
    }
    
    public int getColumn() {
        return column;
    }
    
    /**
     * 访问者模式接口
     */
    public abstract <T> T accept(ASTVisitor<T> visitor);
}
