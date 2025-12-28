package com.jpython.runtime;

import java.util.*;

/**
 * Python实例对象
 */
public class PyInstance extends PyObject {
    private final PyClass pyClass;
    private final Map<String, PyObject> attributes;
    
    public PyInstance(PyClass pyClass) {
        this.pyClass = pyClass;
        this.attributes = new HashMap<>();
    }
    
    public PyClass getPyClass() {
        return pyClass;
    }
    
    @Override
    public String getTypeName() {
        return pyClass.getName();
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        if (attributes.containsKey("__str__")) {
            PyObject strMethod = attributes.get("__str__");
            if (strMethod.isCallable()) {
                return strMethod.call().toStr();
            }
        }
        return "<" + pyClass.getName() + " instance>";
    }
    
    @Override
    public PyObject getAttribute(String name) {
        if (attributes.containsKey(name)) {
            return attributes.get(name);
        }
        
        PyObject classAttr = pyClass.getAttribute(name);
        if (classAttr instanceof PyFunction) {
            return new PyBoundMethod(this, (PyFunction) classAttr);
        }
        return classAttr;
    }
    
    @Override
    public void setAttribute(String name, PyObject value) {
        attributes.put(name, value);
    }
}
