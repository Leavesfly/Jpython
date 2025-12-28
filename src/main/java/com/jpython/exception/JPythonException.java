package com.jpython.exception;

import com.jpython.lexer.Token;

/**
 * JPython异常基类 - 包含位置信息的解析和编译错误
 */
public class JPythonException extends RuntimeException {
    private final int line;
    private final int column;
    
    public JPythonException(String message) {
        super(message);
        this.line = -1;
        this.column = -1;
    }
    
    public JPythonException(String message, int line, int column) {
        super(formatMessage(message, line, column));
        this.line = line;
        this.column = column;
    }
    
    public JPythonException(String message, Token token) {
        this(message, token.getLine(), token.getColumn());
    }
    
    public JPythonException(String message, Throwable cause) {
        super(message, cause);
        this.line = -1;
        this.column = -1;
    }
    
    public int getLine() {
        return line;
    }
    
    public int getColumn() {
        return column;
    }
    
    private static String formatMessage(String message, int line, int column) {
        if (line > 0) {
            return String.format("%s [Line %d, Column %d]", message, line, column);
        }
        return message;
    }
}
