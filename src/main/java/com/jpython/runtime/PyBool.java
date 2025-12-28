package com.jpython.runtime;

/**
 * Python Boolean类型
 */
public class PyBool extends PyObject {
    public static final PyBool TRUE = new PyBool(true);
    public static final PyBool FALSE = new PyBool(false);
    
    private final boolean value;
    
    private PyBool(boolean value) {
        this.value = value;
    }
    
    public static PyBool of(boolean value) {
        return value ? TRUE : FALSE;
    }
    
    public boolean getValue() {
        return value;
    }
    
    @Override
    public String getTypeName() {
        return "bool";
    }
    
    @Override
    public boolean toBoolean() {
        return value;
    }
    
    @Override
    public String toStr() {
        return value ? "True" : "False";
    }
    
    @Override
    public boolean eq(PyObject other) {
        if (other instanceof PyBool) {
            return value == ((PyBool) other).value;
        }
        return false;
    }
}
