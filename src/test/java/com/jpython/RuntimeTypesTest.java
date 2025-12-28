package com.jpython;

import com.jpython.runtime.*;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 运行时类型系统单元测试
 */
public class RuntimeTypesTest {

    @Test
    public void testPyInteger() {
        PyInteger num = new PyInteger(42);
        assertEquals("int", num.getTypeName());
        assertEquals(42L, num.getValue());
        assertTrue(num.toBoolean());
        assertEquals("42", num.toStr());
        
        PyInteger zero = new PyInteger(0);
        assertFalse(zero.toBoolean());
    }

    @Test
    public void testPyFloat() {
        PyFloat num = new PyFloat(3.14);
        assertEquals("float", num.getTypeName());
        assertEquals(3.14, num.getValue(), 0.001);
        assertTrue(num.toBoolean());
        assertEquals("3.14", num.toStr());
    }

    @Test
    public void testPyString() {
        PyString str = new PyString("hello");
        assertEquals("str", str.getTypeName());
        assertEquals("hello", str.getValue());
        assertTrue(str.toBoolean());
        assertEquals("hello", str.toStr());
        
        PyString empty = new PyString("");
        assertFalse(empty.toBoolean());
    }

    @Test
    public void testPyBool() {
        PyBool trueVal = PyBool.TRUE;
        PyBool falseVal = PyBool.FALSE;
        
        assertEquals("bool", trueVal.getTypeName());
        assertTrue(trueVal.toBoolean());
        assertFalse(falseVal.toBoolean());
        assertEquals("True", trueVal.toStr());
        assertEquals("False", falseVal.toStr());
    }

    @Test
    public void testPyNone() {
        PyNone none = PyNone.INSTANCE;
        assertEquals("NoneType", none.getTypeName());
        assertFalse(none.toBoolean());
        assertEquals("None", none.toStr());
    }

    @Test
    public void testPyList() {
        PyList list = new PyList(Arrays.asList(
            new PyInteger(1),
            new PyInteger(2),
            new PyInteger(3)
        ));
        
        assertEquals("list", list.getTypeName());
        assertEquals(3, list.length());
        assertTrue(list.toBoolean());
        assertEquals("[1, 2, 3]", list.toStr());
        
        PyList empty = new PyList();
        assertFalse(empty.toBoolean());
    }

    @Test
    public void testPyListOperations() {
        PyList list = new PyList();
        list.append(new PyInteger(1));
        list.append(new PyInteger(2));
        
        assertEquals(2, list.length());
        assertEquals(1L, ((PyInteger) list.getItem(new PyInteger(0))).getValue());
    }

    @Test
    public void testPyDict() {
        Map<String, PyObject> data = new HashMap<>();
        data.put("name", new PyString("Alice"));
        data.put("age", new PyInteger(30));
        
        PyDict dict = new PyDict(data);
        assertEquals("dict", dict.getTypeName());
        assertTrue(dict.toBoolean());
        
        PyString name = (PyString) dict.get("name");
        assertEquals("Alice", name.getValue());
    }

    @Test
    public void testPyTuple() {
        PyTuple tuple = new PyTuple(Arrays.asList(
            new PyInteger(1),
            new PyString("hello")
        ));
        
        assertEquals("tuple", tuple.getTypeName());
        assertEquals(2, tuple.length());
        assertTrue(tuple.toBoolean());
    }

    @Test
    public void testPySlice() {
        PySlice slice = new PySlice(1L, 5L, 2L);
        assertEquals(1L, slice.getStart().longValue());
        assertEquals(5L, slice.getEnd().longValue());
        assertEquals(2L, slice.getStep().longValue());
    }

    @Test
    public void testPyException() {
        PyException exc = PyException.valueError("Invalid value");
        assertEquals("ValueError", exc.getExceptionType());
        assertEquals("Invalid value", exc.getMessage());
        assertTrue(exc.toStr().contains("ValueError"));
    }

    @Test
    public void testPyModule() {
        PyModule module = new PyModule("mymodule");
        module.define("PI", new PyFloat(3.14159));
        module.define("version", new PyString("1.0"));
        
        assertEquals("module", module.getTypeName());
        assertEquals("mymodule", module.getName());
        assertTrue(module.has("PI"));
        assertFalse(module.has("notexist"));
        
        PyFloat pi = (PyFloat) module.get("PI");
        assertEquals(3.14159, pi.getValue(), 0.00001);
    }
}
