package com.jpython.runtime;

/**
 * Python None类型
 */
public class PyNone extends PyObject {
    public static final PyNone INSTANCE = new PyNone();
    
    private PyNone() {}
    
    @Override
    public String getTypeName() {
        return "NoneType";
    }
    
    @Override
    public boolean toBoolean() {
        return false;
    }
    
    @Override
    public String toStr() {
        return "None";
    }
    
    @Override
    public boolean eq(PyObject other) {
        return other instanceof PyNone;
    }
}
