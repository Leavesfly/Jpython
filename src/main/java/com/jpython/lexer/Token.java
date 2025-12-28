package com.jpython.lexer;

/**
 * Token类 - 词法单元
 */
public class Token {
    private final TokenType type;
    private final String value;
    private final int line;
    private final int column;
    
    public Token(TokenType type, String value, int line, int column) {
        this.type = type;
        this.value = value;
        this.line = line;
        this.column = column;
    }
    
    public Token(TokenType type, int line, int column) {
        this(type, "", line, column);
    }
    
    public TokenType getType() {
        return type;
    }
    
    public String getValue() {
        return value;
    }
    
    public int getLine() {
        return line;
    }
    
    public int getColumn() {
        return column;
    }
    
    public boolean is(TokenType type) {
        return this.type == type;
    }
    
    public boolean isOneOf(TokenType... types) {
        for (TokenType type : types) {
            if (this.type == type) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        if (value.isEmpty()) {
            return String.format("Token(%s, %d:%d)", type, line, column);
        }
        return String.format("Token(%s, '%s', %d:%d)", type, value, line, column);
    }
}
