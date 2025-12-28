package com.jpython.runtime;

import java.util.*;

/**
 * Python Tuple类型
 */
public class PyTuple extends PyObject {
    private final List<PyObject> elements;
    
    public PyTuple(List<PyObject> elements) {
        this.elements = new ArrayList<>(elements);
    }
    
    public List<PyObject> getElements() {
        return elements;
    }
    
    @Override
    public String getTypeName() {
        return "tuple";
    }
    
    @Override
    public boolean toBoolean() {
        return !elements.isEmpty();
    }
    
    @Override
    public String toStr() {
        if (elements.isEmpty()) {
            return "()";
        }
        StringBuilder sb = new StringBuilder("(");
        for (int i = 0; i < elements.size(); i++) {
            if (i > 0) sb.append(", ");
            PyObject elem = elements.get(i);
            if (elem instanceof PyString) {
                sb.append(elem.toRepr());
            } else {
                sb.append(elem.toStr());
            }
        }
        if (elements.size() == 1) {
            sb.append(",");
        }
        sb.append(")");
        return sb.toString();
    }
    
    @Override
    public int length() {
        return elements.size();
    }
    
    @Override
    public PyObject getItem(PyObject key) {
        if (key instanceof PyInteger) {
            int index = (int) ((PyInteger) key).getValue();
            if (index < 0) {
                index += elements.size();
            }
            if (index >= 0 && index < elements.size()) {
                return elements.get(index);
            }
            throw new RuntimeException("tuple index out of range");
        }
        return super.getItem(key);
    }
    
    @Override
    public PyIterator getIterator() {
        return new PyIterator() {
            private int index = 0;
            
            @Override
            public boolean hasNext() {
                return index < elements.size();
            }
            
            @Override
            public PyObject next() {
                return elements.get(index++);
            }
        };
    }
}
