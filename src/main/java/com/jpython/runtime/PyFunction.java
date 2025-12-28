package com.jpython.runtime;

import com.jpython.parser.ast.Statement;
import com.jpython.interpreter.Environment;
import java.util.List;

/**
 * Python函数类型
 */
public class PyFunction extends PyObject {
    private final String name;
    private final List<String> parameters;
    private final List<Statement> body;
    private final Environment closure;
    
    public PyFunction(String name, List<String> parameters, List<Statement> body, Environment closure) {
        this.name = name;
        this.parameters = parameters;
        this.body = body;
        this.closure = closure;
    }
    
    public String getName() {
        return name;
    }
    
    public List<String> getParameters() {
        return parameters;
    }
    
    public List<Statement> getBody() {
        return body;
    }
    
    public Environment getClosure() {
        return closure;
    }
    
    @Override
    public String getTypeName() {
        return "function";
    }
    
    @Override
    public boolean toBoolean() {
        return true;
    }
    
    @Override
    public String toStr() {
        return "<function " + name + ">";
    }
    
    @Override
    public boolean isCallable() {
        return true;
    }
}
