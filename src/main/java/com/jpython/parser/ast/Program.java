package com.jpython.parser.ast;

import java.util.List;

/**
 * 程序根节点
 */
public class Program extends ASTNode {
    private final List<Statement> statements;
    
    public Program(List<Statement> statements) {
        this.statements = statements;
    }
    
    public List<Statement> getStatements() {
        return statements;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitProgram(this);
    }
}
