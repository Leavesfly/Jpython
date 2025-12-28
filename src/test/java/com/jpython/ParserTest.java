package com.jpython;

import com.jpython.lexer.Lexer;
import com.jpython.lexer.Token;
import com.jpython.parser.SimpleParser;
import com.jpython.parser.ast.*;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Parser单元测试
 */
public class ParserTest {

    @Test
    public void testParseAssignment() {
        String source = "x = 10\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertEquals(1, program.getStatements().size());
        Statement stmt = program.getStatements().get(0);
        assertTrue(stmt instanceof Assignment);
        
        Assignment assignment = (Assignment) stmt;
        assertEquals("x", assignment.getTarget());
        assertTrue(assignment.getValue() instanceof IntegerLiteral);
    }

    @Test
    public void testParseBinaryOp() {
        String source = "result = 3 + 5\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        Assignment assignment = (Assignment) program.getStatements().get(0);
        assertTrue(assignment.getValue() instanceof BinaryOp);
        
        BinaryOp binOp = (BinaryOp) assignment.getValue();
        assertEquals(BinaryOp.Operator.ADD, binOp.getOperator());
    }

    @Test
    public void testParseFunctionDef() {
        String source = "def add(a, b):\n    return a + b\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertEquals(1, program.getStatements().size());
        assertTrue(program.getStatements().get(0) instanceof FunctionDef);
        
        FunctionDef funcDef = (FunctionDef) program.getStatements().get(0);
        assertEquals("add", funcDef.getName());
        assertEquals(2, funcDef.getParameters().size());
        assertEquals("a", funcDef.getParameters().get(0));
        assertEquals("b", funcDef.getParameters().get(1));
    }

    @Test
    public void testParseIfStatement() {
        String source = "if x > 0:\n    y = 1\nelse:\n    y = 0\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertTrue(program.getStatements().get(0) instanceof IfStatement);
        IfStatement ifStmt = (IfStatement) program.getStatements().get(0);
        
        assertNotNull(ifStmt.getCondition());
        assertFalse(ifStmt.getThenBranch().isEmpty());
        assertNotNull(ifStmt.getElseBranch());
    }

    @Test
    public void testParseWhileLoop() {
        String source = "while x < 10:\n    x = x + 1\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertTrue(program.getStatements().get(0) instanceof WhileStatement);
        WhileStatement whileStmt = (WhileStatement) program.getStatements().get(0);
        
        assertNotNull(whileStmt.getCondition());
        assertFalse(whileStmt.getBody().isEmpty());
    }

    @Test
    public void testParseForLoop() {
        String source = "for i in range(10):\n    print(i)\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertTrue(program.getStatements().get(0) instanceof ForStatement);
        ForStatement forStmt = (ForStatement) program.getStatements().get(0);
        
        assertEquals("i", forStmt.getVariable());
        assertNotNull(forStmt.getIterable());
        assertFalse(forStmt.getBody().isEmpty());
    }

    @Test
    public void testParseFunctionCall() {
        String source = "print(\"hello\")\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        ExpressionStatement exprStmt = (ExpressionStatement) program.getStatements().get(0);
        assertTrue(exprStmt.getExpression() instanceof FunctionCall);
        
        FunctionCall call = (FunctionCall) exprStmt.getExpression();
        assertTrue(call.getFunction() instanceof Identifier);
        assertEquals(1, call.getArguments().size());
    }

    @Test
    public void testParseListLiteral() {
        String source = "nums = [1, 2, 3]\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        Assignment assignment = (Assignment) program.getStatements().get(0);
        assertTrue(assignment.getValue() instanceof ListLiteral);
        
        ListLiteral list = (ListLiteral) assignment.getValue();
        assertEquals(3, list.getElements().size());
    }

    @Test
    public void testParseDictLiteral() {
        String source = "data = {\"name\": \"Alice\", \"age\": 30}\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        Assignment assignment = (Assignment) program.getStatements().get(0);
        assertTrue(assignment.getValue() instanceof DictLiteral);
        
        DictLiteral dict = (DictLiteral) assignment.getValue();
        assertEquals(2, dict.getEntries().size());
    }

    @Test
    public void testParseClassDef() {
        String source = "class Person:\n    def __init__(self):\n        pass\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertTrue(program.getStatements().get(0) instanceof ClassDef);
        ClassDef classDef = (ClassDef) program.getStatements().get(0);
        
        assertEquals("Person", classDef.getName());
        assertFalse(classDef.getBody().isEmpty());
    }

    @Test
    public void testParseImport() {
        String source = "import math\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertTrue(program.getStatements().get(0) instanceof ImportStatement);
        ImportStatement importStmt = (ImportStatement) program.getStatements().get(0);
        
        assertEquals("math", importStmt.getModuleName());
    }

    @Test
    public void testParseTryExcept() {
        String source = "try:\n    x = 1\nexcept:\n    y = 2\n";
        Lexer lexer = new Lexer(source);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        
        assertTrue(program.getStatements().get(0) instanceof TryStatement);
        TryStatement tryStmt = (TryStatement) program.getStatements().get(0);
        
        assertFalse(tryStmt.getTryBlock().isEmpty());
        assertFalse(tryStmt.getExceptClauses().isEmpty());
    }
}
