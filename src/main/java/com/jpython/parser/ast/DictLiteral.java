package com.jpython.parser.ast;

import java.util.List;

/**
 * 字典字面量
 */
public class DictLiteral extends Expression {
    private final List<DictEntry> entries;
    
    public DictLiteral(List<DictEntry> entries) {
        this.entries = entries;
    }
    
    public List<DictEntry> getEntries() {
        return entries;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitDictLiteral(this);
    }
    
    public static class DictEntry {
        private final Expression key;
        private final Expression value;
        
        public DictEntry(Expression key, Expression value) {
            this.key = key;
            this.value = value;
        }
        
        public Expression getKey() {
            return key;
        }
        
        public Expression getValue() {
            return value;
        }
    }
}
