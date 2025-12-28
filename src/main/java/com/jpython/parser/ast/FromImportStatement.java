package com.jpython.parser.ast;

import java.util.List;

/**
 * From...Import语句
 */
public class FromImportStatement extends Statement {
    private final String moduleName;
    private final List<ImportItem> items;
    
    public FromImportStatement(String moduleName, List<ImportItem> items) {
        this.moduleName = moduleName;
        this.items = items;
    }
    
    public String getModuleName() {
        return moduleName;
    }
    
    public List<ImportItem> getItems() {
        return items;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitFromImportStatement(this);
    }
    
    public static class ImportItem {
        private final String name;
        private final String alias;
        
        public ImportItem(String name, String alias) {
            this.name = name;
            this.alias = alias;
        }
        
        public String getName() {
            return name;
        }
        
        public String getAlias() {
            return alias;
        }
    }
}
