package com.jpython.runtime;

import java.util.*;

public class PyModule extends PyObject {
    private final String name;
    private final Map<String, PyObject> attributes;
    private String file;
    
    public PyModule(String name) {
        this.name = name;
        this.attributes = new HashMap<>();
        this.file = null;
    }
    
    public String getName() {
        return name;
    }
    
    public void setFile(String file) {
        this.file = file;
    }
    
    public String getFile() {
        return file;
    }
    
    public void define(String name, PyObject value) {
        attributes.put(name, value);
    }
    
    public PyObject get(String name) {
        if (attributes.containsKey(name)) {
            return attributes.get(name);
        }
        throw new RuntimeException("module '" + this.name + "' has no attribute '" + name + "'");
    }
    
    public boolean has(String name) {
        return attributes.containsKey(name);
    }
    
    @Override
    public String getTypeName() {
        return "module";
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        return "<module '" + name + "'>";
    }
    
    @Override
    public PyObject getAttribute(String name) {
        return get(name);
    }
    
    @Override
    public void setAttribute(String name, PyObject value) {
        define(name, value);
    }
    
    public Map<String, PyObject> getAttributes() {
        return new HashMap<>(attributes);
    }
}
