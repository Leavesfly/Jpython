package com.jpython;

import com.jpython.lexer.Lexer;
import com.jpython.lexer.Token;
import com.jpython.lexer.TokenType;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Lexer单元测试
 */
public class LexerTest {

    @Test
    public void testBasicTokens() {
        String source = "x = 10";
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.IDENTIFIER, tokens.get(0).getType());
        assertEquals("x", tokens.get(0).getValue());
        assertEquals(TokenType.ASSIGN, tokens.get(1).getType());
        assertEquals(TokenType.INTEGER, tokens.get(2).getType());
        assertEquals("10", tokens.get(2).getValue());
    }

    @Test
    public void testKeywords() {
        String source = "if else while for def class";
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.IF, tokens.get(0).getType());
        assertEquals(TokenType.ELSE, tokens.get(1).getType());
        assertEquals(TokenType.WHILE, tokens.get(2).getType());
        assertEquals(TokenType.FOR, tokens.get(3).getType());
        assertEquals(TokenType.DEF, tokens.get(4).getType());
        assertEquals(TokenType.CLASS, tokens.get(5).getType());
    }

    @Test
    public void testOperators() {
        String source = "+ - * / == != < > <= >=";
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.PLUS, tokens.get(0).getType());
        assertEquals(TokenType.MINUS, tokens.get(1).getType());
        assertEquals(TokenType.STAR, tokens.get(2).getType());
        assertEquals(TokenType.SLASH, tokens.get(3).getType());
        assertEquals(TokenType.EQ, tokens.get(4).getType());
        assertEquals(TokenType.NE, tokens.get(5).getType());
        assertEquals(TokenType.LT, tokens.get(6).getType());
        assertEquals(TokenType.GT, tokens.get(7).getType());
        assertEquals(TokenType.LE, tokens.get(8).getType());
        assertEquals(TokenType.GE, tokens.get(9).getType());
    }

    @Test
    public void testStringLiteral() {
        String source = "\"hello world\"";
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.STRING, tokens.get(0).getType());
        assertEquals("hello world", tokens.get(0).getValue());
    }

    @Test
    public void testNumbers() {
        String source = "42 3.14 0 -5";
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        assertEquals(TokenType.INTEGER, tokens.get(0).getType());
        assertEquals("42", tokens.get(0).getValue());
        assertEquals(TokenType.FLOAT, tokens.get(1).getType());
        assertEquals("3.14", tokens.get(1).getValue());
    }

    @Test
    public void testIndentation() {
        String source = "if True:\n    x = 1\n    y = 2\nz = 3";
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        boolean hasIndent = tokens.stream().anyMatch(t -> t.getType() == TokenType.INDENT);
        boolean hasDedent = tokens.stream().anyMatch(t -> t.getType() == TokenType.DEDENT);
        
        assertTrue(hasIndent, "Should have INDENT token");
        assertTrue(hasDedent, "Should have DEDENT token");
    }

    @Test
    public void testComments() {
        String source = "x = 1  # this is a comment\ny = 2";
        Lexer lexer = new Lexer(source);
        List<Token> tokens = lexer.tokenize();
        
        // 注释应该被忽略
        boolean hasComment = tokens.stream().anyMatch(t -> 
            t.getValue() != null && t.getValue().contains("comment"));
        assertFalse(hasComment, "Comments should be ignored");
    }
}
