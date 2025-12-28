package com.jpython.runtime;

/**
 * Python内置函数类型
 */
public class PyBuiltinFunction extends PyObject {
    public interface BuiltinImpl {
        PyObject call(PyObject... args);
    }
    
    private final String name;
    private final BuiltinImpl impl;
    
    public PyBuiltinFunction(String name, BuiltinImpl impl) {
        this.name = name;
        this.impl = impl;
    }
    
    @Override
    public String getTypeName() {
        return "builtin_function_or_method";
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        return "<built-in function " + name + ">";
    }
    
    @Override
    public boolean isCallable() {
        return true;
    }
    
    @Override
    public PyObject call(PyObject... args) {
        return impl.call(args);
    }
}
