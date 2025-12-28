package com.jpython.interpreter;

import com.jpython.runtime.PyObject;
import java.util.*;

/**
 * 环境/作用域管理 - 管理变量绑定
 */
public class Environment {
    private final Map<String, PyObject> variables = new HashMap<>();
    private final Environment parent;
    
    public Environment() {
        this.parent = null;
    }
    
    public Environment(Environment parent) {
        this.parent = parent;
    }
    
    /**
     * 定义变量
     */
    public void define(String name, PyObject value) {
        variables.put(name, value);
    }
    
    /**
     * 获取变量值
     */
    public PyObject get(String name) {
        if (variables.containsKey(name)) {
            return variables.get(name);
        }
        if (parent != null) {
            return parent.get(name);
        }
        throw new RuntimeException("NameError: name '" + name + "' is not defined");
    }
    
    /**
     * 设置变量值（可能在父作用域）
     */
    public void set(String name, PyObject value) {
        if (variables.containsKey(name)) {
            variables.put(name, value);
            return;
        }
        if (parent != null) {
            parent.set(name, value);
            return;
        }
        // 如果不存在，就创建
        variables.put(name, value);
    }
    
    /**
     * 检查变量是否存在
     */
    public boolean has(String name) {
        if (variables.containsKey(name)) {
            return true;
        }
        if (parent != null) {
            return parent.has(name);
        }
        return false;
    }
    
    /**
     * 获取所有变量（包括父作用域）
     */
    public Map<String, PyObject> getAllVariables() {
        Map<String, PyObject> all = new HashMap<>();
        if (parent != null) {
            all.putAll(parent.getAllVariables());
        }
        all.putAll(variables);
        return all;
    }
}
