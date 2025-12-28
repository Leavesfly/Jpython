package com.jpython.lexer;

import com.jpython.exception.JPythonException;

import java.util.*;

/**
 * Lexer词法分析器 - 将Python源代码转换为Token流
 * 支持Python的缩进敏感语法
 */
public class Lexer {
    private final String source;
    private int position = 0;
    private int line = 1;
    private int column = 1;
    private char currentChar;
    
    // 缩进栈，用于处理Python的缩进语法
    private final Stack<Integer> indentStack = new Stack<>();
    private final List<Token> tokens = new ArrayList<>();
    private int pendingDedents = 0;
    
    // 关键字映射
    private static final Map<String, TokenType> KEYWORDS = new HashMap<>();
    
    static {
        KEYWORDS.put("and", TokenType.AND);
        KEYWORDS.put("or", TokenType.OR);
        KEYWORDS.put("not", TokenType.NOT);
        KEYWORDS.put("if", TokenType.IF);
        KEYWORDS.put("elif", TokenType.ELIF);
        KEYWORDS.put("else", TokenType.ELSE);
        KEYWORDS.put("while", TokenType.WHILE);
        KEYWORDS.put("for", TokenType.FOR);
        KEYWORDS.put("in", TokenType.IN);
        KEYWORDS.put("def", TokenType.DEF);
        KEYWORDS.put("class", TokenType.CLASS);
        KEYWORDS.put("return", TokenType.RETURN);
        KEYWORDS.put("pass", TokenType.PASS);
        KEYWORDS.put("break", TokenType.BREAK);
        KEYWORDS.put("continue", TokenType.CONTINUE);
        KEYWORDS.put("True", TokenType.TRUE);
        KEYWORDS.put("False", TokenType.FALSE);
        KEYWORDS.put("None", TokenType.NONE);
        KEYWORDS.put("import", TokenType.IMPORT);
        KEYWORDS.put("from", TokenType.FROM);
        KEYWORDS.put("as", TokenType.AS);
        KEYWORDS.put("try", TokenType.TRY);
        KEYWORDS.put("except", TokenType.EXCEPT);
        KEYWORDS.put("finally", TokenType.FINALLY);
        KEYWORDS.put("raise", TokenType.RAISE);
        KEYWORDS.put("with", TokenType.WITH);
        KEYWORDS.put("lambda", TokenType.LAMBDA);
        KEYWORDS.put("yield", TokenType.YIELD);
        KEYWORDS.put("global", TokenType.GLOBAL);
        KEYWORDS.put("nonlocal", TokenType.NONLOCAL);
        KEYWORDS.put("is", TokenType.IS);
    }
    
    public Lexer(String source) {
        this.source = source;
        this.currentChar = source.isEmpty() ? '\0' : source.charAt(0);
        this.indentStack.push(0); // 初始缩进为0
    }
    
    /**
     * 词法分析入口
     */
    public List<Token> tokenize() {
        while (currentChar != '\0') {
            // 跳过空格（但不是行首的空格，行首空格用于计算缩进）
            if (currentChar == ' ' && column > 1) {
                skipWhitespace();
                continue;
            }
            
            // 跳过注释
            if (currentChar == '#') {
                skipComment();
                continue;
            }
            
            // 处理换行
            if (currentChar == '\n') {
                handleNewline();
                continue;
            }
            
            // 处理字符串
            if (currentChar == '"' || currentChar == '\'') {
                tokens.add(readString());
                continue;
            }
            
            // 处理数字
            if (Character.isDigit(currentChar)) {
                tokens.add(readNumber());
                continue;
            }
            
            // 处理标识符和关键字
            if (Character.isLetter(currentChar) || currentChar == '_') {
                tokens.add(readIdentifier());
                continue;
            }
            
            // 处理运算符和分隔符
            Token op = readOperator();
            if (op != null) {
                tokens.add(op);
                continue;
            }
            
            throw new JPythonException("Unexpected character: '" + currentChar + "' at " + line + ":" + column);
        }
        
        // 文件结束时，添加剩余的DEDENT
        while (indentStack.size() > 1) {
            indentStack.pop();
            tokens.add(new Token(TokenType.DEDENT, line, column));
        }
        
        tokens.add(new Token(TokenType.EOF, line, column));
        return tokens;
    }
    
    private void advance() {
        if (currentChar == '\n') {
            line++;
            column = 1;
        } else {
            column++;
        }
        
        position++;
        currentChar = position < source.length() ? source.charAt(position) : '\0';
    }
    
    private char peek(int offset) {
        int pos = position + offset;
        return pos < source.length() ? source.charAt(pos) : '\0';
    }
    
    private void skipWhitespace() {
        while (currentChar == ' ' || currentChar == '\t') {
            advance();
        }
    }
    
    private void skipComment() {
        while (currentChar != '\n' && currentChar != '\0') {
            advance();
        }
    }
    
    private void handleNewline() {
        int startLine = line;
        int startColumn = column;
        
        // 跳过换行符
        advance();
        
        // 跳过空行和只有注释的行
        while (currentChar == '\n' || currentChar == '#' || 
               (currentChar == ' ' && peek(0) == '\n')) {
            if (currentChar == '#') {
                skipComment();
            }
            if (currentChar == '\n') {
                advance();
            }
            if (currentChar == ' ') {
                advance();
            }
        }
        
        // 如果到了文件末尾，不添加NEWLINE
        if (currentChar == '\0') {
            return;
        }
        
        // 计算新行的缩进
        int indent = 0;
        while (currentChar == ' ' || currentChar == '\t') {
            indent += (currentChar == '\t') ? 4 : 1;
            advance();
        }
        
        // 如果这一行是空的或只有注释，不处理缩进
        if (currentChar == '\n' || currentChar == '#' || currentChar == '\0') {
            return;
        }
        
        // 添加NEWLINE token
        tokens.add(new Token(TokenType.NEWLINE, startLine, startColumn));
        
        // 处理缩进变化
        int currentIndent = indentStack.peek();
        if (indent > currentIndent) {
            indentStack.push(indent);
            tokens.add(new Token(TokenType.INDENT, line, 1));
        } else if (indent < currentIndent) {
            while (!indentStack.isEmpty() && indentStack.peek() > indent) {
                indentStack.pop();
                tokens.add(new Token(TokenType.DEDENT, line, 1));
            }
            if (indentStack.isEmpty() || indentStack.peek() != indent) {
                throw new JPythonException("Indentation error at line " + line);
            }
        }
    }
    
    private Token readString() {
        int startLine = line;
        int startColumn = column;
        char quote = currentChar;
        advance(); // 跳过开始引号
        
        StringBuilder sb = new StringBuilder();
        
        // 检查是否是三引号字符串
        boolean isTripleQuote = false;
        if (currentChar == quote && peek(1) == quote) {
            isTripleQuote = true;
            advance();
            advance();
        }
        
        while (currentChar != '\0') {
            if (isTripleQuote) {
                if (currentChar == quote && peek(1) == quote && peek(2) == quote) {
                    advance();
                    advance();
                    advance();
                    break;
                }
            } else {
                if (currentChar == quote) {
                    advance();
                    break;
                }
                if (currentChar == '\n') {
                    throw new JPythonException("Unterminated string at " + startLine + ":" + startColumn);
                }
            }
            
            // 处理转义字符
            if (currentChar == '\\') {
                advance();
                switch (currentChar) {
                    case 'n': sb.append('\n'); break;
                    case 't': sb.append('\t'); break;
                    case 'r': sb.append('\r'); break;
                    case '\\': sb.append('\\'); break;
                    case '\'': sb.append('\''); break;
                    case '"': sb.append('"'); break;
                    default: sb.append(currentChar);
                }
                advance();
            } else {
                sb.append(currentChar);
                advance();
            }
        }
        
        return new Token(TokenType.STRING, sb.toString(), startLine, startColumn);
    }
    
    private Token readNumber() {
        int startLine = line;
        int startColumn = column;
        StringBuilder sb = new StringBuilder();
        
        boolean isFloat = false;
        
        while (Character.isDigit(currentChar) || currentChar == '.') {
            if (currentChar == '.') {
                if (isFloat) break; // 第二个小数点，停止
                isFloat = true;
            }
            sb.append(currentChar);
            advance();
        }
        
        String numStr = sb.toString();
        TokenType type = isFloat ? TokenType.FLOAT : TokenType.INTEGER;
        return new Token(type, numStr, startLine, startColumn);
    }
    
    private Token readIdentifier() {
        int startLine = line;
        int startColumn = column;
        StringBuilder sb = new StringBuilder();
        
        while (Character.isLetterOrDigit(currentChar) || currentChar == '_') {
            sb.append(currentChar);
            advance();
        }
        
        String identifier = sb.toString();
        TokenType type = KEYWORDS.getOrDefault(identifier, TokenType.IDENTIFIER);
        return new Token(type, identifier, startLine, startColumn);
    }
    
    private Token readOperator() {
        int startLine = line;
        int startColumn = column;
        char ch = currentChar;
        
        switch (ch) {
            case '+':
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.PLUS_ASSIGN, "+=", startLine, startColumn);
                }
                return new Token(TokenType.PLUS, "+", startLine, startColumn);
                
            case '-':
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.MINUS_ASSIGN, "-=", startLine, startColumn);
                }
                if (currentChar == '>') {
                    advance();
                    return new Token(TokenType.ARROW, "->", startLine, startColumn);
                }
                return new Token(TokenType.MINUS, "-", startLine, startColumn);
                
            case '*':
                advance();
                if (currentChar == '*') {
                    advance();
                    return new Token(TokenType.POWER, "**", startLine, startColumn);
                }
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.STAR_ASSIGN, "*=", startLine, startColumn);
                }
                return new Token(TokenType.STAR, "*", startLine, startColumn);
                
            case '/':
                advance();
                if (currentChar == '/') {
                    advance();
                    return new Token(TokenType.DOUBLE_SLASH, "//", startLine, startColumn);
                }
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.SLASH_ASSIGN, "/=", startLine, startColumn);
                }
                return new Token(TokenType.SLASH, "/", startLine, startColumn);
                
            case '%':
                advance();
                return new Token(TokenType.PERCENT, "%", startLine, startColumn);
                
            case '=':
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.EQ, "==", startLine, startColumn);
                }
                return new Token(TokenType.ASSIGN, "=", startLine, startColumn);
                
            case '!':
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.NE, "!=", startLine, startColumn);
                }
                break;
                
            case '<':
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.LE, "<=", startLine, startColumn);
                }
                return new Token(TokenType.LT, "<", startLine, startColumn);
                
            case '>':
                advance();
                if (currentChar == '=') {
                    advance();
                    return new Token(TokenType.GE, ">=", startLine, startColumn);
                }
                return new Token(TokenType.GT, ">", startLine, startColumn);
                
            case '(':
                advance();
                return new Token(TokenType.LPAREN, "(", startLine, startColumn);
                
            case ')':
                advance();
                return new Token(TokenType.RPAREN, ")", startLine, startColumn);
                
            case '[':
                advance();
                return new Token(TokenType.LBRACKET, "[", startLine, startColumn);
                
            case ']':
                advance();
                return new Token(TokenType.RBRACKET, "]", startLine, startColumn);
                
            case '{':
                advance();
                return new Token(TokenType.LBRACE, "{", startLine, startColumn);
                
            case '}':
                advance();
                return new Token(TokenType.RBRACE, "}", startLine, startColumn);
                
            case ',':
                advance();
                return new Token(TokenType.COMMA, ",", startLine, startColumn);
                
            case ':':
                advance();
                return new Token(TokenType.COLON, ":", startLine, startColumn);
                
            case ';':
                advance();
                return new Token(TokenType.SEMICOLON, ";", startLine, startColumn);
                
            case '.':
                advance();
                return new Token(TokenType.DOT, ".", startLine, startColumn);
        }
        
        return null;
    }
}
