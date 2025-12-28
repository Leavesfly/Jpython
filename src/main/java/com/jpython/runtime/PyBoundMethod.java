package com.jpython.runtime;

/**
 * 绑定方法 - 将实例和方法绑定在一起
 */
public class PyBoundMethod extends PyObject {
    private final PyInstance instance;
    private final PyFunction function;
    
    public PyBoundMethod(PyInstance instance, PyFunction function) {
        this.instance = instance;
        this.function = function;
    }
    
    public PyInstance getInstance() {
        return instance;
    }
    
    public PyFunction getFunction() {
        return function;
    }
    
    @Override
    public String getTypeName() {
        return "method";
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        return "<bound method " + function.getName() + ">";
    }
    
    @Override
    public boolean isCallable() {
        return true;
    }
    
    @Override
    public PyObject call(PyObject... args) {
        // PyBoundMethod在Interpreter中特殊处理，不应直接调用
        throw new RuntimeException("PyBoundMethod.call() should not be called directly");
    }
}
