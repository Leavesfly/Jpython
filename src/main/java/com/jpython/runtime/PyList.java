package com.jpython.runtime;

import java.util.*;

/**
 * Python List类型
 */
public class PyList extends PyObject {
    private final List<PyObject> elements;
    
    public PyList() {
        this.elements = new ArrayList<>();
    }
    
    public PyList(List<PyObject> elements) {
        this.elements = new ArrayList<>(elements);
    }
    
    public List<PyObject> getElements() {
        return elements;
    }
    
    @Override
    public String getTypeName() {
        return "list";
    }
    
    @Override
    public boolean toBoolean() {
        return !elements.isEmpty();
    }
    
    @Override
    public String toStr() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < elements.size(); i++) {
            if (i > 0) sb.append(", ");
            PyObject elem = elements.get(i);
            if (elem instanceof PyString) {
                sb.append(elem.toRepr());
            } else {
                sb.append(elem.toStr());
            }
        }
        sb.append("]");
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
            throw new RuntimeException("list index out of range");
        }
        return super.getItem(key);
    }
    
    @Override
    public void setItem(PyObject key, PyObject value) {
        if (key instanceof PyInteger) {
            int index = (int) ((PyInteger) key).getValue();
            if (index < 0) {
                index += elements.size();
            }
            if (index >= 0 && index < elements.size()) {
                elements.set(index, value);
                return;
            }
            throw new RuntimeException("list assignment index out of range");
        }
        super.setItem(key, value);
    }
    
    @Override
    public PyObject add(PyObject other) {
        if (other instanceof PyList) {
            List<PyObject> newList = new ArrayList<>(elements);
            newList.addAll(((PyList) other).elements);
            return new PyList(newList);
        }
        return super.add(other);
    }
    
    public void append(PyObject item) {
        elements.add(item);
    }
    
    public PyList getSlice(PySlice slice) {
        int size = elements.size();
        int start = slice.getStart() != null ? slice.getStart().intValue() : 0;
        int end = slice.getEnd() != null ? slice.getEnd().intValue() : size;
        int step = slice.getStep().intValue();
        
        if (start < 0) start += size;
        if (end < 0) end += size;
        start = Math.max(0, Math.min(start, size));
        end = Math.max(0, Math.min(end, size));
        
        List<PyObject> result = new ArrayList<>();
        if (step > 0) {
            for (int i = start; i < end; i += step) {
                result.add(elements.get(i));
            }
        } else if (step < 0) {
            for (int i = start; i > end; i += step) {
                result.add(elements.get(i));
            }
        }
        return new PyList(result);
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
