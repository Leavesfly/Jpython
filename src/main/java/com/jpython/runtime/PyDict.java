package com.jpython.runtime;

import java.util.*;

/**
 * Python Dict类型
 */
public class PyDict extends PyObject {
    private final Map<String, PyObject> map;
    
    public PyDict() {
        this.map = new HashMap<>();
    }
    
    public PyDict(Map<String, PyObject> map) {
        this.map = new HashMap<>(map);
    }
    
    public Map<String, PyObject> getMap() {
        return map;
    }
    
    @Override
    public String getTypeName() {
        return "dict";
    }
    
    @Override
    public boolean toBoolean() {
        return !map.isEmpty();
    }
    
    @Override
    public String toStr() {
        if (map.isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, PyObject> entry : map.entrySet()) {
            if (!first) sb.append(", ");
            first = false;
            sb.append("'").append(entry.getKey()).append("': ");
            PyObject value = entry.getValue();
            if (value instanceof PyString) {
                sb.append(value.toRepr());
            } else {
                sb.append(value.toStr());
            }
        }
        sb.append("}");
        return sb.toString();
    }
    
    @Override
    public int length() {
        return map.size();
    }
    
    @Override
    public PyObject getItem(PyObject key) {
        String keyStr = key.toStr();
        if (map.containsKey(keyStr)) {
            return map.get(keyStr);
        }
        throw new RuntimeException("KeyError: '" + keyStr + "'");
    }
    
    @Override
    public void setItem(PyObject key, PyObject value) {
        map.put(key.toStr(), value);
    }
    
    public void put(String key, PyObject value) {
        map.put(key, value);
    }
    
    public PyObject get(String key) {
        return map.get(key);
    }
    
    public boolean containsKey(String key) {
        return map.containsKey(key);
    }
}
