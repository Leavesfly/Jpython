package com.jpython.parser.ast;

import java.util.List;

/**
 * Try语句
 */
public class TryStatement extends Statement {
    private final List<Statement> tryBlock;
    private final List<ExceptClause> exceptClauses;
    private final List<Statement> finallyBlock;
    
    public TryStatement(List<Statement> tryBlock, List<ExceptClause> exceptClauses, 
                       List<Statement> finallyBlock) {
        this.tryBlock = tryBlock;
        this.exceptClauses = exceptClauses;
        this.finallyBlock = finallyBlock;
    }
    
    public List<Statement> getTryBlock() {
        return tryBlock;
    }
    
    public List<ExceptClause> getExceptClauses() {
        return exceptClauses;
    }
    
    public List<Statement> getFinallyBlock() {
        return finallyBlock;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitTryStatement(this);
    }
    
    public static class ExceptClause {
        private final String exceptionType;
        private final String variable;
        private final List<Statement> body;
        
        public ExceptClause(String exceptionType, String variable, List<Statement> body) {
            this.exceptionType = exceptionType;
            this.variable = variable;
            this.body = body;
        }
        
        public String getExceptionType() {
            return exceptionType;
        }
        
        public String getVariable() {
            return variable;
        }
        
        public List<Statement> getBody() {
            return body;
        }
    }
}
