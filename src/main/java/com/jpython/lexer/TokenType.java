package com.jpython.lexer;

/**
 * Token类型枚举
 */
public enum TokenType {
    // 字面量
    INTEGER,        // 123
    FLOAT,          // 3.14
    STRING,         // "hello" or 'hello'
    TRUE,           // True
    FALSE,          // False
    NONE,           // None
    
    // 标识符和关键字
    IDENTIFIER,     // variable_name
    
    // 关键字
    AND,            // and
    OR,             // or
    NOT,            // not
    IF,             // if
    ELIF,           // elif
    ELSE,           // else
    WHILE,          // while
    FOR,            // for
    IN,             // in
    DEF,            // def
    CLASS,          // class
    RETURN,         // return
    PASS,           // pass
    BREAK,          // break
    CONTINUE,       // continue
    IMPORT,         // import
    FROM,           // from
    AS,             // as
    TRY,            // try
    EXCEPT,         // except
    FINALLY,        // finally
    RAISE,          // raise
    WITH,           // with
    LAMBDA,         // lambda
    YIELD,          // yield
    GLOBAL,         // global
    NONLOCAL,       // nonlocal
    IS,             // is
    
    // 运算符
    PLUS,           // +
    MINUS,          // -
    STAR,           // *
    SLASH,          // /
    DOUBLE_SLASH,   // //
    PERCENT,        // %
    POWER,          // **
    
    EQ,             // ==
    NE,             // !=
    LT,             // <
    GT,             // >
    LE,             // <=
    GE,             // >=
    
    ASSIGN,         // =
    PLUS_ASSIGN,    // +=
    MINUS_ASSIGN,   // -=
    STAR_ASSIGN,    // *=
    SLASH_ASSIGN,   // /=
    
    // 分隔符
    LPAREN,         // (
    RPAREN,         // )
    LBRACKET,       // [
    RBRACKET,       // ]
    LBRACE,         // {
    RBRACE,         // }
    COMMA,          // ,
    COLON,          // :
    SEMICOLON,      // ;
    DOT,            // .
    ARROW,          // ->
    
    // 特殊token
    NEWLINE,        // \n
    INDENT,         // 缩进增加
    DEDENT,         // 缩进减少
    EOF,            // 文件结束
    
    // 注释（通常会被忽略）
    COMMENT         // # comment
}
