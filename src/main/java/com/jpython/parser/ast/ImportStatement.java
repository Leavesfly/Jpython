package com.jpython.parser.ast;

/**
 * Import语句
 */
public class ImportStatement extends Statement {
    private final String moduleName;
    private final String alias;
    
    public ImportStatement(String moduleName, String alias) {
        this.moduleName = moduleName;
        this.alias = alias;
    }
    
    public String getModuleName() {
        return moduleName;
    }
    
    public String getAlias() {
        return alias;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitImportStatement(this);
    }
}
