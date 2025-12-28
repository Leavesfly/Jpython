package com.jpython.parser.ast;

import java.util.List;

/**
 * If语句
 */
public class IfStatement extends Statement {
    private final Expression condition;
    private final List<Statement> thenBranch;
    private final List<Statement> elseBranch;
    private final List<ElifClause> elifClauses;
    
    public IfStatement(Expression condition, List<Statement> thenBranch, 
                      List<ElifClause> elifClauses, List<Statement> elseBranch) {
        this.condition = condition;
        this.thenBranch = thenBranch;
        this.elifClauses = elifClauses;
        this.elseBranch = elseBranch;
    }
    
    public Expression getCondition() {
        return condition;
    }
    
    public List<Statement> getThenBranch() {
        return thenBranch;
    }
    
    public List<ElifClause> getElifClauses() {
        return elifClauses;
    }
    
    public List<Statement> getElseBranch() {
        return elseBranch;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitIfStatement(this);
    }
    
    public static class ElifClause {
        private final Expression condition;
        private final List<Statement> body;
        
        public ElifClause(Expression condition, List<Statement> body) {
            this.condition = condition;
            this.body = body;
        }
        
        public Expression getCondition() {
            return condition;
        }
        
        public List<Statement> getBody() {
            return body;
        }
    }
}
