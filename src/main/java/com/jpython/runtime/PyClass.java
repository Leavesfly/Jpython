package com.jpython.runtime;

import com.jpython.parser.ast.Statement;
import com.jpython.interpreter.Environment;
import java.util.*;

public class PyClass extends PyObject {
    private final String name;
    private final PyClass superclass;
    private final Map<String, PyObject> methods;
    private final Map<String, PyObject> attributes;
    
    public PyClass(String name, PyClass superclass) {
        this.name = name;
        this.superclass = superclass;
        this.methods = new HashMap<>();
        this.attributes = new HashMap<>();
    }
    
    public String getName() {
        return name;
    }
    
    public void addMethod(String name, PyObject method) {
        methods.put(name, method);
    }
    
    public void addAttribute(String name, PyObject value) {
        attributes.put(name, value);
    }
    
    @Override
    public String getTypeName() {
        return "type";
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        return "<class '" + name + "'>";
    }
    
    @Override
    public boolean isCallable() {
        return true;
    }
    
    @Override
    public PyObject call(PyObject... args) {
        PyInstance instance = new PyInstance(this);
        
        // 调用__init__方法初始化实例
        if (methods.containsKey("__init__")) {
            PyObject initMethod = methods.get("__init__");
            if (initMethod instanceof PyFunction) {
                PyFunction initFunc = (PyFunction) initMethod;
                // 通过Interpreter调用，不直接调用PyBoundMethod
                // 这里直接给解释器用，暂时调用PyFunction并手动绑定self
                // 实际上应该由Interpreter处理，但现在不知道如何获取Interpreter实例
                // 所以暂时留空，让__init__在Interpreter中调用
            }
        }
        
        return instance;
    }
    
    @Override
    public PyObject getAttribute(String name) {
        if (methods.containsKey(name)) {
            return methods.get(name);
        }
        if (attributes.containsKey(name)) {
            return attributes.get(name);
        }
        if (superclass != null) {
            return superclass.getAttribute(name);
        }
        throw new RuntimeException("type object '" + this.name + "' has no attribute '" + name + "'");
    }
}
