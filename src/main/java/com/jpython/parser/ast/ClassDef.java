package com.jpython.parser.ast;

import java.util.List;

/**
 * 类定义
 */
public class ClassDef extends Statement {
    private final String name;
    private final String superclass;
    private final List<Statement> body;
    
    public ClassDef(String name, String superclass, List<Statement> body) {
        this.name = name;
        this.superclass = superclass;
        this.body = body;
    }
    
    public String getName() {
        return name;
    }
    
    public String getSuperclass() {
        return superclass;
    }
    
    public List<Statement> getBody() {
        return body;
    }
    
    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visitClassDef(this);
    }
}
