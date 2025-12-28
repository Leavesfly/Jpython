package com.jpython;

import com.jpython.interpreter.SimpleInterpreter;
import com.jpython.lexer.Lexer;
import com.jpython.parser.SimpleParser;
import com.jpython.parser.ast.Program;
import com.jpython.runtime.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Interpreter单元测试
 */
public class InterpreterTest {

    private SimpleInterpreter interpreter;
    private ByteArrayOutputStream outputStream;

    @BeforeEach
    public void setUp() {
        interpreter = new SimpleInterpreter();
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    private void executeCode(String code) {
        Lexer lexer = new Lexer(code);
        SimpleParser parser = new SimpleParser(lexer.tokenize());
        Program program = parser.parse();
        interpreter.execute(program);
    }

    @Test
    public void testBasicArithmetic() {
        executeCode("result = 3 + 5\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertEquals(8L, ((PyInteger) result).getValue());
    }

    @Test
    public void testVariableAssignment() {
        executeCode("x = 10\ny = 20\nz = x + y\n");
        PyObject z = interpreter.getCurrentEnv().get("z");
        assertEquals(30L, ((PyInteger) z).getValue());
    }

    @Test
    public void testFunctionDefinition() {
        executeCode("def add(a, b):\n    return a + b\nresult = add(3, 5)\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertEquals(8L, ((PyInteger) result).getValue());
    }

    @Test
    public void testIfStatement() {
        executeCode("x = 10\nif x > 5:\n    y = 1\nelse:\n    y = 0\n");
        PyObject y = interpreter.getCurrentEnv().get("y");
        assertEquals(1L, ((PyInteger) y).getValue());
    }

    @Test
    public void testWhileLoop() {
        executeCode("i = 0\nsum = 0\nwhile i < 5:\n    sum = sum + i\n    i = i + 1\n");
        PyObject sum = interpreter.getCurrentEnv().get("sum");
        assertEquals(10L, ((PyInteger) sum).getValue());
    }

    @Test
    public void testForLoop() {
        executeCode("total = 0\nfor i in range(5):\n    total = total + i\n");
        PyObject total = interpreter.getCurrentEnv().get("total");
        assertEquals(10L, ((PyInteger) total).getValue());
    }

    @Test
    public void testListOperations() {
        executeCode("nums = [1, 2, 3]\nnums.append(4)\nresult = len(nums)\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertEquals(4L, ((PyInteger) result).getValue());
    }

    @Test
    public void testDictOperations() {
        executeCode("data = {\"name\": \"Alice\", \"age\": 30}\nname = data[\"name\"]\n");
        PyObject name = interpreter.getCurrentEnv().get("name");
        assertEquals("Alice", ((PyString) name).getValue());
    }

    @Test
    public void testStringOperations() {
        executeCode("text = \"hello\"\nresult = len(text)\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertEquals(5L, ((PyInteger) result).getValue());
    }

    @Test
    public void testBooleanLogic() {
        executeCode("a = True\nb = False\nresult = a and not b\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertTrue(result.toBoolean());
    }

    @Test
    public void testComparison() {
        executeCode("result = 5 > 3\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertTrue(result.toBoolean());
    }

    @Test
    public void testPrintFunction() {
        executeCode("print(\"hello\")\n");
        String output = outputStream.toString().trim();
        assertEquals("hello", output);
    }

    @Test
    public void testMultipleAssignment() {
        executeCode("a, b = 10, 20\n");
        PyObject a = interpreter.getCurrentEnv().get("a");
        PyObject b = interpreter.getCurrentEnv().get("b");
        assertEquals(10L, ((PyInteger) a).getValue());
        assertEquals(20L, ((PyInteger) b).getValue());
    }

    @Test
    public void testListComprehension() {
        executeCode("squares = [x * x for x in range(5)]\n");
        PyObject squares = interpreter.getCurrentEnv().get("squares");
        assertTrue(squares instanceof PyList);
        assertEquals(5, ((PyList) squares).length());
    }

    @Test
    public void testLambda() {
        executeCode("add = lambda x, y: x + y\nresult = add(3, 5)\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertEquals(8L, ((PyInteger) result).getValue());
    }

    @Test
    public void testClassInstantiation() {
        executeCode("class Person:\n    def __init__(self, name):\n        self.name = name\np = Person(\"Alice\")\n");
        PyObject p = interpreter.getCurrentEnv().get("p");
        assertTrue(p instanceof PyInstance);
    }

    @Test
    public void testExceptionHandling() {
        executeCode("try:\n    x = 1\nexcept:\n    x = 0\n");
        PyObject x = interpreter.getCurrentEnv().get("x");
        assertEquals(1L, ((PyInteger) x).getValue());
    }

    @Test
    public void testSliceOperation() {
        executeCode("nums = [0, 1, 2, 3, 4]\nresult = nums[1:3]\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertTrue(result instanceof PyList);
        assertEquals(2, ((PyList) result).length());
    }

    @Test
    public void testStringSlice() {
        executeCode("text = \"hello\"\nresult = text[0:3]\n");
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertEquals("hel", ((PyString) result).getValue());
    }

    @Test
    public void testNestedFunction() {
        String code = "def outer():\n" +
                      "    x = 10\n" +
                      "    def inner():\n" +
                      "        return x\n" +
                      "    return inner()\n" +
                      "result = outer()\n";
        executeCode(code);
        PyObject result = interpreter.getCurrentEnv().get("result");
        assertEquals(10L, ((PyInteger) result).getValue());
    }
}
